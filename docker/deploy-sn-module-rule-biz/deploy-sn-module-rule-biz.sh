#!/bin/bash

module_name="rule"
container_name="kxc-$module_name"
time=$(date "+%Y.%m.%d")

echo "$container_name version: $time"
echo "stop and remove container_name"
sudo docker stop $container_name && docker rm $container_name

echo "building image: $container_name:$time"
sudo docker build -t $container_name:"$time" .

echo "run container..."
docker run -d --name=$container_name \
  --net=host \
  --cpus 1.5  \     # 防止 CPU 爆炸
  --restart always \
  --privileged=true \
  -p 48099:48099 \
  -v /home/data/kxc-data/"$module_name"/logs:/data/sn-"$module_name"/logs \
  "$container_name":"$time"

echo "container is running, use command 'docker logs -f $container_name' "
