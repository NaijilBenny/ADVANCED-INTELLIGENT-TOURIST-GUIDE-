import os

import functools
from flask import *
from werkzeug.utils import secure_filename

from src.dbconnectionnew import *

app=Flask(__name__)
app.secret_key="1234"


def login_required(func):
	@functools.wraps(func)
	def secure_function():
		if "lid" not in session:
			return render_template('login_index.html')
		return func()
	return secure_function


@app.route("/")
def main():
    return render_template("login_index.html")

@app.route('/log',methods=['post'])
def log():
    uname=request.form['textfield']
    psw=request.form['textfield2']
    qry="SELECT * FROM `login` where `username`=%s AND `password`=%s"
    val=(uname,psw)
    res=selectone(qry,val)

    if res is None:
        return '''<script>alert("Invalid username or password");window.location='/'</script>'''
    elif res['type']=='admin':
        session['lid']=res['login_id']
        return '''<script>alert("welcome admin");window.location='/ahome'</script>'''
    elif res['type']=='hospitality':
        session['lid']=res['login_id']
        return '''<script>alert("welcome Hospitality");window.location='/h_home'</script>'''
    else:
        return '''<script>alert("invalid");window.location='/'</script>'''

@app.route('/logout')
@login_required
def logout():
	session.clear()
	return redirect('/')

@app.route("/hreg")
def hreg():
    return render_template("reg_index.html")

@app.route('/reg_hos',methods=['post'])
def reg_hos():
    name=request.form['textfield']
    place=request.form['textfield2']
    post=request.form['textfield3']
    pin=request.form['textfield4']
    contact=request.form['textfield5']
    email=request.form['textfield6']
    username=request.form['textfield7']
    password=request.form['textfield8']
    lati=request.form['textfield9']
    longi=request.form['textfield10']

    qry="INSERT INTO `login` VALUES(NULL,%s,%s,'pending')"
    val=(username,password)
    res=iud(qry,val)

    qry1="INSERT INTO `hospatalty` VALUES(NULL,%s,%s,%s,%s,%s,%s,%s,%s,%s)"
    val1=(str(res),name,place,post,pin,contact,email,lati,longi)
    iud(qry1,val1)
    return  '''<script>alert("successfullt added");window.location='/'</script>'''

#===========================================ADMIN==================================================

@app.route("/ahome")
@login_required
def ahome():
    return render_template("admin/admin_index.html")

@app.route('/view_imp_places')
@login_required
def view_imp_places():
    qry="select * from place"
    res=selectall(qry)
    return render_template('admin/view_imp_places.html',data=res)

@app.route('/delete_place')
@login_required
def delete_place():
    id = request.args.get('id')
    qry = "DELETE FROM `place` WHERE `place_id`=%s"
    res = iud(qry, id)
    return '''<script>alert("Deleted");window.location='/view_imp_places#about'</script>'''



@app.route("/aimportant")
@login_required
def aimportant():
    return render_template("admin/addimportantplaces.html")

@app.route('/add_imp_place',methods=['post'])
@login_required
def add_imp_place():
    place=request.form['textfield']
    detail=request.form['textarea']
    lati=request.form['textfield2']
    longi=request.form['textfield3']

    img=request.files['file']
    filename=secure_filename(img.filename)
    img.save(os.path.join('static/place',filename))

    qry="INSERT INTO `place` VALUES (NULL,%s,%s,%s,%s,%s,%s)"
    val=(session['lid'],place,detail,lati,longi,filename)
    iud(qry,val)
    return  '''<script>alert("successfullt added");window.location='/view_imp_places#about'</script>'''

@app.route('/edit_imp_place')
@login_required
def edit_imp_place():
    id=request.args.get('id')
    session['plid']=id
    q="SELECT * FROM `place` WHERE `place_id`=%s"
    res=selectone(q,id)
    return render_template('admin/edit_imp_places.html',data=res)

@app.route('/edit_imp_placepost',methods=['post'])
@login_required
def edit_imp_placepost():
    try:
        place=request.form['textfield']
        detail=request.form['textarea']
        lati=request.form['textfield2']
        longi=request.form['textfield3']

        img=request.files['file']
        filename=secure_filename(img.filename)
        img.save(os.path.join('static/place',filename))

        qry="UPDATE `place` SET `name`=%s,`details`=%s,`latitude`=%s,`longitude`=%s,`image`=%s WHERE `place_id`=%s"
        val=(place,detail,lati,longi,filename,session['plid'])
        iud(qry,val)
        return  '''<script>alert("successfullt Edited");window.location='/view_imp_places#about'</script>'''
    except:
        place = request.form['textfield']
        detail = request.form['textarea']
        lati = request.form['textfield2']
        longi = request.form['textfield3']

        qry="UPDATE `place` SET `name`=%s,`details`=%s,`latitude`=%s,`longitude`=%s WHERE `place_id`=%s"
        val = ( place, detail, lati, longi,session['plid'])
        iud(qry, val)
        return '''<script>alert("successfullt Edited");window.location='/view_imp_places#about'</script>'''



@app.route("/verifyhospitalilty")
@login_required
def verifyhospitalilty():
    qry="SELECT `hospatalty`.*,`login`.* FROM `hospatalty` JOIN `login` ON `hospatalty`.`hl_id` = `login`.`login_id` WHERE `login`.`type`='pending'"
    res=selectall(qry)
    return render_template("admin/verifyhospitalilty.html",data=res)

@app.route('/accept_hos')
@login_required
def accept_hos():
    id=request.args.get('id')
    qry="UPDATE `login` SET `type` ='hospitality' WHERE `login_id`=%s"
    res=iud(qry,id)
    return  '''<script>alert("Accepted");window.location='/verifyhospitalilty#about'</script>'''

@app.route('/reject_hos')
@login_required
def reject_hos():
    id=request.args.get('id')
    qry="UPDATE `login` SET `type` ='rejected' WHERE `login_id`=%s"
    res=iud(qry,id)
    return  '''<script>alert("Rejected");window.location='/verifyhospitalilty#about'</script>'''

@app.route("/viewcomplaint")
@login_required
def viewcomplaint():
    return render_template("admin/viewcomplaintandsendreply.html")

@app.route("/viewcomplaint_post",methods=['post'])
@login_required
def viewcomplaint_post():
    type=request.form['select']
    if type=='user':
        qry="SELECT `complaint`.*,`user`.`fname`,`name` as `nname` FROM `complaint` JOIN `user` ON `complaint`.`ul_id`=`user`.`ul_id`"
        res=selectall(qry)
        return render_template("admin/viewcomplaintandsendreply.html",data=res)
    elif type=='hosp':
        qry="SELECT `complaint`.*,`hospatalty`.`name` AS `nname` FROM `complaint` JOIN `hospatalty` ON `complaint`.`ul_id`=`hospatalty`.`hl_id`"
        res=selectall(qry)
        return render_template("admin/viewcomplaintandsendreply.html",data=res)
    else:
        return render_template("admin/viewcomplaintandsendreply.html",status="ok")

@app.route("/sendreply")
@login_required
def sendreply():
    id=request.args.get('id')
    session['cmid']=id
    return render_template("admin/sendreply.html")

@app.route('/rply',methods=['post'])
@login_required
def rply():
    repl=request.form['textfield']
    qry="UPDATE `complaint` SET `reply`=%s WHERE `com_id`=%s"
    val=(repl,session['cmid'])
    res=iud(qry,val)
    return '''<script>alert("Send successfully");window.location='/viewcomplaint#about'</script>'''

@app.route("/viewplaces")
@login_required
def viewplaces():
    qry="SELECT `place`.*,`user`.* FROM `place` JOIN `user` ON `place`.`ul_id`=`user`.`ul_id`"
    res=selectall(qry)
    return render_template("admin/viewplaces.html",data=res)

@app.route('/delete_user_place')
@login_required
def delete_user_place():
    id=request.args.get('id')
    qry="DELETE FROM `place` WHERE `place_id`=%s"
    res=iud(qry,id)
    return  '''<script>alert("Deleted");window.location='/viewplaces#about'</script>'''



#===========================================HOS===========================================
@app.route("/h_home")
@login_required
def hos1():
    return render_template("hos/hospitality_index.html")

@app.route("/addfac")
@login_required
def addfac():
    return render_template("hos/add fac.html")

@app.route("/addfac1", methods=['post'])
@login_required
def addfac1():

    facility=request.form['textfield']
    details=request.form['textfield2']


    img=request.files['file']
    filename=secure_filename(img.filename)
    img.save(os.path.join('static/facility', filename))
    qry="INSERT INTO `fecilities` VALUE (NULL,%s,%s,%s,%s)"
    val=(session['lid'],facility,details,filename)
    iud(qry,val)
    return  '''<script>alert("successfullt added");window.location='/fac#about'</script>'''

@app.route('/delete_facilities')
@login_required
def delete_facilities():
    id = request.args.get('id')
    qry = "DELETE FROM `fecilities` WHERE `f_id`=%s"
    res = iud(qry, id)
    return '''<script>alert("Deleted");window.location='/fac#about'</script>'''

@app.route("/editfac")
@login_required
def editfac():
    id=request.args.get('id')
    session['facid']=id
    qry="SELECT * FROM `fecilities` WHERE `f_id`=%s"
    res=selectone(qry,id)
    return render_template("hos/edit_fac.html",data=res)

@app.route("/editfac1", methods=['post'])
@login_required
def editfac1():
    try:
        facility = request.form['textfield']
        details = request.form['textfield2']

        img = request.files['file']
        filename = secure_filename(img.filename)
        img.save(os.path.join('static/facility', filename))

        qry = "UPDATE `fecilities` SET `fecility`=%s,`details`=%s,`image`=%s WHERE `f_id`=%s"
        val = (facility, details, filename, session['facid'])
        iud(qry, val)
        return '''<script>alert("successfullt Edited");window.location='/fac#about'</script>'''
    except:
        facility = request.form['textfield']
        details = request.form['textfield2']


        qry = "UPDATE `fecilities` SET `fecility`=%s,`details`=%s WHERE `f_id`=%s"
        val = (facility, details, session['facid'])
        iud(qry, val)
        return '''<script>alert("successfullt added");window.location='/fac#about'</script>'''


@app.route("/fac")
@login_required
def fac():
    qry="SELECT*FROM `fecilities` WHERE hosl_id=%s"
    res=selectall2(qry,session['lid'])
    return render_template("hos/fac.html",val=res)

@app.route("/feed")
@login_required

def feed():
    qry="SELECT `feedback`.*,`user`.* FROM `feedback` JOIN `user` ON `feedback`.`ul_id`=`user`.`ul_id` WHERE `feedback`.`h_id`=%s"
    res=selectall2(qry,session['lid'])
    return render_template("hos/feed.html", val=res)


@app.route("/viewrating")
@login_required
def viewrating():
    qry1 = "  SELECT `ratinfg`.*,USER .`fname`,NAME FROM `ratinfg`  JOIN USER ON  user.`ul_id`=`ratinfg`.`ul_id` WHERE `ratinfg`.`p_id`=%s"
    res1 = selectall2(qry1, session['lid'])

    return render_template("hos/view rating.html",val1=res1)

# @app.route("/viewrating1",methods=['post'])
# @login_required
# def viewrating1():
#     # place=request.form['select']
#     # qry="select * from `place`"
#     # res=selectall(qry)
#     qry1="  SELECT `ratinfg`.*,USER .`fname`,NAME FROM `ratinfg`  JOIN USER ON  user.`ul_id`=`ratinfg`.`ul_id` WHERE `ratinfg`.`p_id`=%s"
#     res1=selectall2(qry1,session['lid'])
#     return render_template("hos/view rating.html")


@app.route('/roomrateinfo')
@login_required
def roomrateinfo():
    qry = "SELECT * FROM `room` WHERE `hos_id`=%s"
    res = selectall2(qry,session['lid'])
    return render_template("hos/view room rate info.html", val=res)


@app.route('/edit_room_info')
@login_required
def edit_room_info():
    id = request.args.get('id')
    session['room_id'] = id
    qry = "SELECT * FROM `room` WHERE `room_id`=%s"
    res = selectone(qry,id)
    return render_template("hos/edit_room.html", val=res)



@app.route('/delete_room')
@login_required
def delete_room():
    id=request.args.get('id')
    qry="DELETE FROM `room` WHERE `room_id`=%s"
    iud(qry,id)
    return '''<script>alert("Deleted");window.location='/roomrateinfo#about'</script>'''

@app.route("/view_complaint")
@login_required
def view_complaint():
    qry="SELECT * FROM `complaint` WHERE `ul_id`=%s"
    res=selectall2(qry,session['lid'])
    print(res)
    return render_template("hos/view_complaint.html",data=res)

@app.route('/complaint')
@login_required
def complaint():
    return render_template('hos/coplaint.html')

@app.route('/send_complaint',methods=['post'])
@login_required
def send_complaint():
    complain=request.form['textfield']
    qry="INSERT INTO `complaint` VALUES (NULL,%s,%s,CURDATE(),'pending')"
    val=(session['lid'],complain)
    res=iud(qry,val)
    return '''<script>alert("Sended");window.location='/view_complaint#about'</script>'''





@app.route("/add_room")
@login_required
def add_room():
    return render_template("hos/add_room.html")



@app.route('/insert_room_info', methods=['post'])
@login_required
def insert_room_info():
    type = request.form['textfield']
    rate = request.form['textfield2']
    image = request.files['file']

    image_name = secure_filename(image.filename)
    image.save(os.path.join('static/room',image_name))

    qry = "INSERT INTO `room` VALUES(NULL,%s,%s,%s,%s)"
    iud(qry,(session['lid'],type,rate,image_name))

    return '''<script>alert("Success");window.location="roomrateinfo#about"</script>'''


@app.route('/edit_room_info2', methods=['post'])
@login_required
def edit_room_info2():
    try:
        type = request.form['textfield']
        rate = request.form['textfield2']
        image = request.files['file']

        image_name = secure_filename(image.filename)
        image.save(os.path.join('static/room',image_name))

        qry = "UPDATE `room` SET `room_typ`=%s,`rate`=%s,`image`=%s WHERE `room_id`=%s"
        iud(qry,(type,rate,image_name,session['room_id']))

        return '''<script>alert("Success");window.location="roomrateinfo#about"</script>'''
    except:
        type = request.form['textfield']
        rate = request.form['textfield2']
        qry = "UPDATE `room` SET `room_typ`=%s,`rate`=%s WHERE `room_id`=%s"
        iud(qry, (type, rate, session['room_id']))

        return '''<script>alert("Success");window.location="roomrateinfo#about"</script>'''

# @app.route('/vrbooking')
# @login_required
# def vrbooking():
#     qry="select * from place"
#     res=selectall(qry)
#     return render_template('hos/vrbooking.html',data=res)

@app.route("/vrbooking")
@login_required
def vrbooking():
    qry="SELECT `booking`.*,`user`.`fname`,`user`.`name`,`room`.* FROM `booking` JOIN `user` ON `booking`.`u_id`=`user`.`ul_id` JOIN `room` ON `booking`.`r_id`=`room`.`room_id` WHERE `room`.`hos_id`=%s"
    res=selectall2(qry,session['lid'])
    print(res)
    return render_template("hos/vr booking.html",data=res)

@app.route('/accept_b')
@login_required
def accept_b():
    id=request.args.get('id')
    qry="UPDATE booking SET `status`='Accepted' WHERE `b_id`=%s"
    res=iud(qry,id)
    return  '''<script>alert("Accepted");window.location='/vrbooking#about'</script>'''

@app.route('/reject_b')
@login_required
def reject_b():
    id=request.args.get('id')
    qry="UPDATE booking SET `status`='Rejected' WHERE `b_id`=%s"
    res=iud(qry,id)
    return  '''<script>alert("Accepted");window.location='/vrbooking#about'</script>'''


app.run(debug=True)