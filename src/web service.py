import os
from flask import *
from werkzeug.utils import secure_filename

from src.dbconnectionnew import *
app=Flask(__name__)

@app.route('/login_post',methods=['post'])
def login_post():
    uname=request.form['uname']
    password=request.form['pass']
    qry="SELECT * FROM `login` where `username`=%s AND `password`=%s"
    val=(uname,password)
    res=selectone(qry,val)
    print(res)
    if res is None:
        return jsonify({"task":"invalid"})
    else:
        return jsonify({"task": "valid","type":res['type'],"id":res['login_id']})

@app.route('/register', methods=['post'])
def register():
    try:
        fname = request.form['Fname']
        lname = request.form['Lname']
        place = request.form['place']
        post = request.form['post']
        pin = request.form['pin']
        phone = request.form['email']
        email = request.form['phone']
        uname = request.form['uname']
        Pwrd = request.form['psw']

        qry = "INSERT INTO `login` VALUES(NULL,%s,%s,'user')"
        val = (uname, Pwrd)
        s = iud(qry, val)

        qry = "insert into `user` values(Null,%s,%s,%s,%s,%s,%s,%s,%s)"
        val = (str(s), fname, lname, place,post,pin,phone,email)
        iud(qry, val)
        print(iud)
        return jsonify({'task':'valid'})
    except Exception as e:
        print(e)
        return jsonify({'task': 'error'})


@app.route('/sendcomplaint',methods=['post'])
def sendcomplaint():
    uid = request.form["lid"]
    complaint = request.form["comp"]
    qry = "insert into complaint values(null,%s,%s,curdate(),'pending')"
    val = (uid, complaint)
    iud(qry, val)
    return jsonify({'task': 'valid'})


@app.route('/viewreply', methods=['post'])
def viewreply():
    uid = request.form["lid"]
    qry="select * from complaint where ul_id=%s"
    res=selectall2(qry,uid)
    return jsonify(res)


@app.route('/sendfeedback',methods=['post'])
def sendfeedback():
    uid = request.form["lid"]
    hid=request.form["hid"]

    feedback=request.form["feed"]
    qry = "INSERT INTO feedback VALUES (NULL,%s,%s,%s,CURDATE())"
    val = (uid,hid, feedback)
    iud(qry, val)
    return jsonify({'task': 'valid'})

@app.route('/hospitalty', methods=['post'])
def hospitalty():
    qry="SELECT*FROM hospatalty"
    res=selectall(qry)
    return jsonify(res)


@app.route('/addrating', methods=['post'])
def addrating():
    uid=request.form['uid']
    rating = request.form['rating']
    review = request.form['review']
    pid=request.form['pid']
    qry ="INSERT INTO `ratinfg` values(NULL,%s,%s,curdate(),%s,%s,'place')"
    val = (uid, rating,review,pid)
    iud(qry, val)
    return jsonify({'task':'valid'})


@app.route('/addrating_h', methods=['post'])
def addrating_h():
    uid=request.form['uid']
    rating = request.form['rating']
    review = request.form['review']
    pid=request.form['hid']
    qry ="INSERT INTO `ratinfg` values(NULL,%s,%s,curdate(),%s,%s,'hospitality')"
    val = (uid, rating,review,pid)
    iud(qry, val)
    return jsonify({'task':'valid'})



@app.route('/viewplace', methods=['post'])
def viewplace():
    qry="SELECT*FROM`place`"
    res=selectall(qry)
    return jsonify(res)

@app.route('/viewbookingstatus', methods=['post'])
def viewbookingstatus():
    uid = request.form["uid"]
    print(uid)
    qry="SELECT*FROM booking WHERE u_id=%s"
    res=selectall2(qry,uid)
    print(res)

    return jsonify(res)


@app.route('/viewroomsforbooking', methods=['post'])
def viewroomsforbooking():
    hos_id = request.form["hid"]
    print(hos_id)

    qry="SELECT*FROM room WHERE hos_id=%s"
    res=selectall2(qry,hos_id)
    print(res)
    return jsonify(res)

@app.route('/bookroom', methods=['post'])
def bookroom():
    rid = request.form["rid"]
    uid = request.form["uid"]
    date = request.form["date"]
    no_of_days = request.form["no_of_days"]
    qry="INSERT INTO booking VALUE(NULL,%s,%s,'pending',CURDATE(),%s,%s)"
    val=(uid,rid,date,no_of_days)
    iud(qry,val)
    return jsonify({'task':'valid'})

@app.route('/searchplace', methods=['post'])
def searchplace():
    qry="SELECT * FROM `place`"
    res=selectall(qry)
    return jsonify(res)



@app.route('/view_place', methods=['post'])
def view_place():
    pid = request.form["pid"]
    qry="SELECT * FROM `place` WHERE `place_id`=%s"
    res=selectall2(qry,pid)
    return jsonify(res)



@app.route('/addplace', methods=['post'])
def addplace():
    print(request.form)
    print(request.files)


    ul_id = request.form["ul_id"]
    name = request.form["name"]
    details = request.form["details"]
    latitude = request.form["latitude"]
    longitude = request.form["longitude"]
    image = request.files['image']
    filename = secure_filename(image.filename)
    image.save(os.path.join('static/place', filename))
    #
    qry="INSERT INTO `place` VALUES(NULL,%s,%s,%s,%s,%s,%s)"
    val = (ul_id, name,details,latitude,longitude,filename)
    iud(qry, val)

    return jsonify({'task':'valid'})




@app.route('/nearest_hospitality',methods=['post'])
def nearest_hospitality():
    latitude = request.form['lati']
    longitude = request.form['longi']
    print(latitude,"66666666666666666666666666")
    print(longitude,"66666666666666666666666666")

    qry="SELECT `hospatalty`.*, (3959 * ACOS ( COS ( RADIANS(11.973456789) ) * COS( RADIANS( latitude) ) * COS( RADIANS( longitude ) - RADIANS(75.23456786543) ) + SIN ( RADIANS(11.973456789) ) * SIN( RADIANS( latitude ) ))) AS user_distance FROM  `hospatalty`  ORDER BY user_distance"

    s=selectall(qry)
    return jsonify(s)


@app.route('/nearest_place',methods=['post'])
def nearest_place():
    latitude = request.form['lati']
    longitude = request.form['longi']
    print(latitude,"66666666666666666666666666")
    print(longitude,"66666666666666666666666666")
    # qry="SELECT `place`.*, (3959 * ACOS ( COS ( RADIANS(11.973456789) ) * COS( RADIANS( latitude) ) * COS( RADIANS( longitude ) - RADIANS(75.23456786543) ) + SIN ( RADIANS(11.973456789) ) * SIN( RADIANS( latitude ) ))) AS user_distance FROM  `place`  ORDER BY user_distance"
    # qry="SELECT `place`.*,avg(`ratinfg`.`rating`) as rating,(3959 * ACOS ( COS ( RADIANS(11.973456789) ) * COS( RADIANS( latitude) ) * COS( RADIANS( longitude ) - RADIANS(75.23456786543) ) + SIN ( RADIANS(11.973456789) ) * SIN( RADIANS( latitude ) ))) AS user_distance FROM  `place` join `ratinfg` on `place`.`place_id`=`ratinfg`.`p_id` group by `place`.`place_id`"
    qry="  SELECT `place`.*,AVG(`ratinfg`.`rating`) AS rating,(3959 * ACOS ( COS ( RADIANS(11.973456789) ) * COS( RADIANS( latitude) ) * COS( RADIANS( longitude ) - RADIANS(75.23456786543) ) + SIN ( RADIANS(11.973456789) ) * SIN( RADIANS( latitude ) ))) AS user_distance FROM  `place` JOIN `ratinfg` ON `place`.`place_id`=`ratinfg`.`p_id` GROUP BY `place`.`place_id` ORDER BY `ratinfg`.`rating` DESC"

    s=selectall(qry)
    print(s)
    return jsonify(s)




@app.route('/updatelocation',methods=['post'])
def updatelocation():
    lid = request.form['lid']
    lati = request.form['lat']
    longi = request.form['long']
    qry="SELECT * FROM `location` WHERE `u_id`=%s"
    res=selectone(qry,lid)
    if res is None:
        qry="INSERT INTO `location` VALUES(NULL,%s,%s,%s)"
        val=(lid,lati,longi)
        iud(qry,val)
    else:
        qry="UPDATE `location` SET `latitude`=%s,`longitude`=%s WHERE `u_id`=%s"
        val=(lati,longi,lid)
        iud(qry,val)
    return jsonify(status='send')


app.run(host='0.0.0.0',port='5000')



































































