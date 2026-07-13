package z;
import jcifs.smb.NtlmPasswordAuthentication;
import jcifs.smb.SmbFile;

public class gh {
    public static void main(String[] args) throws Exception {
        String usuario = "juan"; // usuario de Samba/Windows
        String password = "1234";
        String dominio = ""; // deja vacío si no hay dominio

        NtlmPasswordAuthentication auth = new NtlmPasswordAuthentication(dominio, usuario, password);

        String url = "smb://192.168.0.239/publico/";
        SmbFile carpeta = new SmbFile(url, auth);

        if (carpeta.exists() && carpeta.isDirectory()) {
            for (SmbFile f : carpeta.listFiles()) {
                System.out.println(f.getName());
            }
        } else {
            System.out.println("No se pudo acceder a la carpeta");
        }
    }
}
