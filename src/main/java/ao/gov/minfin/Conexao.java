package ao.gov.minfin;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.security.PublicKey;
import java.util.Base64;

public class Conexao {

    public static String receber(Socket socket) throws Exception {
        InputStream in = socket.getInputStream();

        /* 2048 / 8 = 256 bytes */
        byte[] infoBytes = new byte[256];
        int bytesLidos = in.read(infoBytes);

        if(bytesLidos > 0)
            return Base64.getEncoder().encodeToString(infoBytes);
        return  "";

    }

    public static PublicKey receberChave(Socket socket) throws Exception{
        InputStream in = socket.getInputStream();
        byte[] infoBytes = new byte[2048];
        int bytesLidos = in.read(infoBytes);

        if(bytesLidos > 0)
            return CriptografiaClientServidor.bytesParaChave(infoBytes);
        return  null;

    }

    public static void enviarChave(Socket socket, PublicKey publicKey) throws  Exception{
        OutputStream out = socket.getOutputStream();
        out.write(publicKey.getEncoded());
    }

    public static void enviar(Socket socket, String textoRequisicao) throws IOException{
        byte[] bytesRequisicao = Base64.getDecoder().decode(textoRequisicao);
        OutputStream out = socket.getOutputStream();
        out.write(bytesRequisicao);
    }
}
