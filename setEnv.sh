#!/bin/bash

# replace string YOUR_XYZ with your actual value
# I.E: sudo sh -c 'echo "twsila_db_port=3306" >> /etc/environment'

sudo sh -c 'echo "twsila_db_port=YOUR_PORT" >> /etc/environment'
sudo sh -c 'echo "twsila_db_host=YOUR_HOST" >> /etc/environment'
sudo sh -c 'echo "twsila_db_username=YOUR_USERNAME" >> /etc/environment'
sudo sh -c 'echo "twsila_db_pw=YOUR_PW" >> /etc/environment'
sudo sh -c 'echo "twsila_jwt_secret=THE_SECRET" >> /etc/environment'
sudo sh -c 'echo "aws_access_key=SOME_KEY" >> /etc/environment'
sudo sh -c 'echo "aws_secret_key=SOME_KEY" >> /etc/environment'
