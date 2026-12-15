CFLAGS:=-c -Wall -Weffc++ -g -std=c++11 -Iinclude
LDFLAGS:=-lboost_system -lpthread

all: FtpClient

FtpClient: bin/ConnectionHandler.o bin/FtpClient.o
	g++ -o bin/FtpClient bin/ConnectionHandler.o bin/FtpClient.o $(LDFLAGS)

bin/ConnectionHandler.o: src/ConnectionHandler.cpp | bin
	g++ $(CFLAGS) -o bin/ConnectionHandler.o src/ConnectionHandler.cpp

bin/FtpClient.o: src/FtpClient.cpp | bin
	g++ $(CFLAGS) -o bin/FtpClient.o src/FtpClient.cpp

bin:
	mkdir -p bin

.PHONY: clean
clean:
	rm -f bin/*
