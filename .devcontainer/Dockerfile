FROM ubuntu:20.04
ARG DEBIAN_FRONTEND=noninteractive
RUN apt-get -y --fix-missing update
RUN apt-get -y upgrade
RUN apt-get -y install openjdk-8-jdk
RUN apt-get -y install python3 python3-pip
RUN apt-get -y install build-essential libboost-all-dev
RUN apt-get -y install git sqlite3
RUN apt-get -y install gdb
RUN apt-get -y install wget

# maven 3.6.3
RUN wget https://archive.apache.org/dist/maven/maven-3/3.6.3/binaries/apache-maven-3.6.3-bin.tar.gz
RUN tar -xvf apache-maven-3.6.3-bin.tar.gz
RUN mv apache-maven-3.6.3 /opt/
RUN rm apache-maven-3.6.3-bin.tar.gz
ENV PATH="/opt/apache-maven-3.6.3/bin:$PATH"

# non-root user with UID 1000 (the UID of the first user on WSL and most Linux hosts),
# so the files created in the mounted project folder belong to the student
RUN useradd -m -u 1000 -s /bin/bash spl
USER spl
WORKDIR /home/spl

