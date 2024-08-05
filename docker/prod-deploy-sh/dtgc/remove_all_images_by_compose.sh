# remove all images created by docker compose build

docker images | grep sn-module-
docker images | grep sn-module- | awk '{print $3}'| xargs docker rmi -f 
docker images | grep sn-gateway
docker images | grep sn-gateway | awk '{print $3}'| xargs docker rmi -f
