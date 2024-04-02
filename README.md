### 실행 방법
```
$ docker-compose up
```

RMF-Web 실행
```
$ docker exec -it innovation-rmf-web /bin/bash 
$ pnpm start
```

Mockup Server 실행
```
$ docker exec -it innovation-mock-server /bin/bash
$ ros2 launch mock_sever mock_server.launch.py
```
