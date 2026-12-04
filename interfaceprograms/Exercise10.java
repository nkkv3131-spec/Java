import javax.crypto.Cipher; import javax.crypto.KeyGenerator; import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets; import java.security.KeyPair; import java.security.KeyPairGenerator; import java.util.Base64;
interface Encryptable { String encrypt(String data) throws Exception; String decrypt(String encryptedData) throws Exception; }
class AES implements Encryptable {
SecretKey key; AES() throws Exception{KeyGenerator g=KeyGenerator.getInstance("AES");g.init(128);key=g.generateKey();}
public String encrypt(String d)throws Exception{Cipher c=Cipher.getInstance("AES");c.init(Cipher.ENCRYPT_MODE,key);return Base64.getEncoder().encodeToString(c.doFinal(d.getBytes(StandardCharsets.UTF_8)));}
public String decrypt(String e)throws Exception{Cipher c=Cipher.getInstance("AES");c.init(Cipher.DECRYPT_MODE,key);return new String(c.doFinal(Base64.getDecoder().decode(e)),StandardCharsets.UTF_8);}
}
class RSA implements Encryptable {
KeyPair pair; RSA()throws Exception{KeyPairGenerator g=KeyPairGenerator.getInstance("RSA");g.initialize(2048);pair=g.generateKeyPair();}
public String encrypt(String d)throws Exception{Cipher c=Cipher.getInstance("RSA");c.init(Cipher.ENCRYPT_MODE,pair.getPublic());return Base64.getEncoder().encodeToString(c.doFinal(d.getBytes(StandardCharsets.UTF_8)));}
public String decrypt(String e)throws Exception{Cipher c=Cipher.getInstance("RSA");c.init(Cipher.DECRYPT_MODE,pair.getPrivate());return new String(c.doFinal(Base64.getDecoder().decode(e)),StandardCharsets.UTF_8);}
}
public class Exercise10 { public static void main(String[] x)throws Exception{String m="Hello Java interfaces!";Encryptable a=new AES();String ae=a.encrypt(m);System.out.println("AES decrypted: "+a.decrypt(ae));Encryptable r=new RSA();String re=r.encrypt(m);System.out.println("RSA decrypted: "+r.decrypt(re));} }
