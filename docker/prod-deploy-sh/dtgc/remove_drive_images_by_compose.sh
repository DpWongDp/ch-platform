# remove all images created by docker compose build

docker images | grep sn-drive
docker images | grep sn-drive | awk '{print $3}'| xargs docker rmi -f
