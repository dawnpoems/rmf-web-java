import websockets
import json
import asyncio

# async def send_messages():
#     async with websockets.connect("ws://localhost:8000/_internal") as ws:
#         while True:
#             try:
#                 message = {"type": "fleet_state_update", "data": {"name": "tinyRobot", "robots": {"tinyRobot1": {"name": "tinyRobot1", "status": "idle", "task_id": "", "unix_millis_time": 2580, "location": {"map": "L1", "x": 10.433053970336914, "y": -5.5750956535339355, "yaw": 1.3286194801330566}, "battery": 1.0, "issues": []}, "tinyRobot2": {"name": "tinyRobot2", "status": "idle", "task_id": "", "unix_millis_time": 2800, "location": {"map": "L1", "x": 20.42369270324707, "y": -5.312098026275635, "yaw": -0.7123880982398987}, "battery": 1.0, "issues": []}}}}
#                 json_msg = json.dumps(message)
#                 await ws.send(json_msg)
#                 await asyncio.sleep(0.1)

#                 message = {'data': {'assigned_to': {'group': 'fleet_0', 'name': 'tinyRobot1'}, 'booking': {'id': 'compose.dispatch-0', 'unix_millis_earliest_start_time': 20873}, 'category': 'go_to_place', 'detail': '', 'original_estimate_millis': 3559, 'status': 'queued', 'unix_millis_finish_time': 24432, 'unix_millis_start_time': 20873}, 'type': 'task_state_update'}
#                 json_msg = json.dumps(message)
#                 await ws.send(json_msg)    
#                 await asyncio.sleep(0.1)

#                 message = {'data': {'active': 1, 'assigned_to': {'group': 'fleet_0', 'name': 'tinyRobot1'}, 'booking': {'id': 'compose.dispatch-0', 'unix_millis_earliest_start_time': 20873}, 'category': 'go_to_place', 'completed': [], 'detail': '', 'estimate_millis': 3459, 'original_estimate_millis': 0, 'pending': [], 'phases': {'1': {'category': 'Go to [place:patrol_A1]', 'detail': 'Moving the robot from [place:tinyRobot1_charger] to [place:patrol_A1]', 'estimate_millis': 3459, 'events': {'0': {'deps': [1], 'detail': 'Moving the robot from [place:tinyRobot1_charger] to [place:patrol_A1]', 'id': 0, 'name': 'Go to [place:patrol_A1]', 'status': 'standby'}, '1': {'deps': [], 'detail': '', 'id': 1, 'name': 'Move to [place:patrol_A1]', 'status': 'standby'}}, 'final_event_id': 0, 'id': 1, 'original_estimate_millis': 3559, 'unix_millis_start_time': 22982}}, 'status': 'standby', 'unix_millis_finish_time': 26541, 'unix_millis_start_time': 22982}, 'type': 'task_state_update'}
#                 json_msg = json.dumps(message)
#                 await ws.send(json_msg)  
#                 await asyncio.sleep(0.1)
                
#                 print('Send websocket messages')

#             except Exception as e:
#                 print(e)
#                 print('Connection closed')
#                 break

async def send_json_from_file(dummy_data):
    async with websockets.connect("ws://localhost:8000/_internal") as ws:
        while True:
            for data in dummy_data:
                try:
                    await ws.send(json.dumps(data))
                    await asyncio.sleep(0.1)
                except Exception as e:
                    print(e)
                    print('Connection closed')


def main(args=None):
    file_path='/root/workspace/src/mock_server/dummy/dummy_data.txt'
    with open(file_path, 'r') as file:
        dummy_data = [json.loads(line.strip()) for line in file]

    asyncio.run(send_json_from_file(dummy_data))

if __name__ == '__main__':
    main()