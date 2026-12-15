package bgu.spl.net.impl.ftp;

import bgu.spl.net.api.MessageEncoderDecoder;

/**
 * Encoder/decoder for the FTP control connection.
 *
 * Every line (command, reply or data block line) ends with LF ("\n"). There is no CR.
 * decodeNextByte() must return the line WITHOUT the LF once the LF byte is read.
 * encode() must append LF to the message.
 *
 * Data blocks (Section 3.5 of main.tex): the count line ends with LF, then exactly n bytes follow,
 * and then one LF ends the block. The decoder must read that last LF and must not return it as a message.
 * The text is read by byte count, not by line, and can be large, so the buffer must grow when needed.
 *
 * TODO (students): implement both methods.
 */
public class FtpEncoderDecoder implements MessageEncoderDecoder<String> {

    @Override
    public String decodeNextByte(byte nextByte) {
        // TODO: collect bytes until LF; return the line (without LF), otherwise return null
        return null;
    }

    @Override
    public byte[] encode(String message) {
        // TODO: return the UTF-8 bytes of message followed by LF
        return new byte[0];
    }
}
