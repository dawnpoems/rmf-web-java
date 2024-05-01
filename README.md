### 실행 방법
```
$ docker-compose up
```

PostgrSQL, API-Server-Java, RMF-API-Gateway 실행
```
docker-compose up 명령어를 통해 자동으로 빌드 및 실행
```

RMF-Web 실행
```
$ docker exec -it innovation-rmf-web /bin/bash
$ pnpm start:psql
```

Mockup Server 실행
```
$ docker exec -it innovation-mock-server /bin/bash
$ ros2 launch mock_sever mock_server.launch.py
```

### Mockup 노드 기능
- 웹소켓 메시지(fleet_state, task_state, task_log) 전송
- /building_map, /door_states 퍼블리시
- /task_request 수신시 /task_response 퍼블리시
- /door_request 수신시 /door_states 변경
