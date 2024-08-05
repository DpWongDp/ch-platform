# remove all images created by docker compose build
docker stop $1 && docker rm $1
docker images | grep $1 | awk '{print $3}'| xargs docker rmi -f 
time=$(date "+%Y.%m.%d")
IMAGE_VERSION="$(date "+%Y.%m.%d")" NACOS_HOST="138.168.1.5" docker-compose -f docker-compose-$1-dt-yml up -d