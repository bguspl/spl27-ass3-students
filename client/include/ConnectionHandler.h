#pragma once

#include <string>
#include <iostream>
#include <boost/asio.hpp>

using boost::asio::ip::tcp;

// All the functions that return bool return false if the connection was closed or failed.
class ConnectionHandler {
private:
	const std::string host_;
	const short port_;
	boost::asio::io_service io_service_;
	tcp::socket socket_;

public:
	// host must be an IP address
	ConnectionHandler(std::string host, short port);

	virtual ~ConnectionHandler();

	bool connect();

	// Blocks until exactly bytesToRead bytes are read.
	bool getBytes(char bytes[], unsigned int bytesToRead);

	bool sendBytes(const char bytes[], int bytesToWrite);

	// Appends the next line to the given string, including the '\n' at its end.
	bool getLine(std::string &line);

	// Sends the line and then '\n'.
	bool sendLine(std::string &line);

	// Same as getLine and sendLine, with a delimiter of your choice.
	bool getFrameAscii(std::string &frame, char delimiter);

	bool sendFrameAscii(const std::string &frame, char delimiter);

	void close();

};
