#include <cstdlib>
#include <iostream>
#include <string>
#include <thread>
#include "../include/ConnectionHandler.h"

/**
 * FTP client for the terminal. The client takes no arguments: the server address is given
 * with the "login" command (see main.tex, section 5).
 *
 * The client runs two threads:
 *  - keyboard thread: reads commands from std::cin and sends the FTP commands to the server
 *  - listening thread: reads lines from the socket, handles the replies and the data blocks,
 *    prints the results, and prints BCAST lines (BCAST add <path> / BCAST del <path>), which the
 *    server can send at any time (main.tex, section 5)
 *
 * Files are read from and written to the current working directory. Open them in binary mode
 * (std::ios::binary), so that the number of bytes sent in a data block is the number of bytes of the file.
 *
 * TODO (students): implement both threads and the commands LOGIN, QUIT, PWD, CWD, MKD, LIST, RETR, STOR and DELE.
 */
int main(int argc, char *argv[]) {
    (void)argc;
    (void)argv;
    // TODO: start the keyboard loop; start the listening thread when "login" opens a connection
    std::cout << "TODO: FtpClient not implemented yet" << std::endl;
    return 0;
}
