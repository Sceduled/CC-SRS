from flask import Flask, request, jsonify
from flask_cors import CORS
import time
import datetime

app = Flask(__name__)
CORS(app)

rooms = [
  { "id": "R101", "name": "ROOM 101", "type": "Computer Lab", "desc": "T16-F01-W01-R01" },
  { "id": "R102", "name": "ROOM 102", "type": "AI Lab", "desc": "T16-F01-W01-R02" },
  { "id": "R103", "name": "ROOM 103", "type": "Classroom", "desc": "T16-F01-W01-R03" },
  { "id": "R201", "name": "ROOM 201", "type": "Classroom", "desc": "T16-F02-W02-R01" },
  { "id": "R202", "name": "ROOM 202", "type": "Electronics Lab", "desc": "T16-F02-W02-R02" },
  { "id": "R305", "name": "ROOM 305", "type": "Computer Lab", "desc": "T16-F03-W03-R05" },
  { "id": "R310", "name": "ROOM 310", "type": "Classroom", "desc": "T16-F03-W03-R10" },
  { "id": "R402", "name": "ROOM 402", "type": "Seminar Hall", "desc": "T16-F04-W04-R02" },
  { "id": "R501", "name": "ROOM 501", "type": "Computer Lab", "desc": "T16-F05-W05-R01" }
]

history = []

@app.route('/login', methods=['POST'])
def login():
    data = request.json
    email = data.get('email')
    password = data.get('password')
    if email and password:
        return jsonify({"success": True, "token": "mock-jwt-token", "user": {"name": "Student", "email": email, "department": "Engineering"}})
    return jsonify({"success": False, "message": "Invalid credentials"}), 400

@app.route('/signup', methods=['POST'])
def signup():
    return jsonify({"success": True, "message": "Account created successfully"})

@app.route('/rooms', methods=['GET'])
def get_rooms():
    return jsonify({"success": True, "data": rooms})

@app.route('/send-command', methods=['POST'])
def send_command():
    data = request.json
    room_id = data.get('roomId')
    device = data.get('device')
    command = data.get('command')
    value = data.get('value')
    
    time.sleep(1) # Simulate delay
    
    message = 'Command executed successfully'
    if device == 'TV':
        if command == 'POWER': message = f"TV powered {value} successfully."
        if command == 'VOLUME': message = "Volume updated."
        if command == 'CHANNEL': message = "Channel updated."
    elif device == 'AC':
        if command == 'POWER': message = f"AC powered {value} successfully."
        if command == 'TEMP': message = f"Temperature changed to {value}°C."
        if command == 'SPEED': message = "Fan speed updated."

    history.insert(0, {
        "id": str(int(time.time() * 1000)),
        "roomId": room_id,
        "device": device,
        "command": command,
        "value": value,
        "time": datetime.datetime.now().isoformat()
    })
    
    if len(history) > 20:
        history.pop()

    return jsonify({"success": True, "message": message})

@app.route('/history', methods=['GET'])
def get_history():
    return jsonify({"success": True, "data": history})

@app.route('/issue', methods=['POST'])
def issue():
    time.sleep(1)
    return jsonify({"success": True, "message": "Issue submitted successfully. Maintenance team notified."})

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000)
