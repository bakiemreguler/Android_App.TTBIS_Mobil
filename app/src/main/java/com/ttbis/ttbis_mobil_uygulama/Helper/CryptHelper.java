package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.util.Base64;

import org.apache.commons.io.FileUtils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class CryptHelper {
    public static final String KEY_SPEC_ALGORITHM = "AES";
    public static final String CIPHER_ALGORITHM = "AES/CBC/PKCS5Padding";
    public static CryptHelper instance = null;
    public static final String PROVIDER = "BC";
    private static   SecretKey secretKey;

    public static CryptHelper getInstance() {

        if (null == instance){
            instance = new CryptHelper();


        }
        return instance;
    }

    public byte[] encode(byte[] fileData) throws Exception {


        byte[] data = getSecretKey().getEncoded();
        SecretKeySpec skeySpec = new SecretKeySpec(data, 0, data.length, KEY_SPEC_ALGORITHM);
        Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM, PROVIDER);
        cipher.init(Cipher.ENCRYPT_MODE, skeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
        return cipher.doFinal(fileData);
    }

    public byte[] decode( byte[] fileData)
            throws Exception {
        byte[] decrypted;
        Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM, PROVIDER);
        cipher.init(Cipher.DECRYPT_MODE, getSecretKey(), new IvParameterSpec(new byte[cipher.getBlockSize()]));
        decrypted = cipher.doFinal(fileData);
        return decrypted;
    }

    /*public void saveSecretKey(SecretKey secretKey) {
        String encodedKey = Base64.encodeToString(secretKey.getEncoded(), Base64.NO_WRAP);
        prefUtils.saveSecretKey(encodedKey);
    }*/

    private   SecretKey getSecretKey() {
        byte[] encodedKey = Base64.decode("bakilerlerhdsahhadhahh", Base64.DEFAULT);
        return new SecretKeySpec(encodedKey, 0, encodedKey.length, KEY_SPEC_ALGORITHM);
    }

    public  void appendStringToEncryptedFile(String message, File encryptedFile,Context context){

        byte[] encryptedFileBytes;
        try {
            encryptedFileBytes = Files.readAllBytes(encryptedFile.toPath());

            byte[] plainData = decode(encryptedFileBytes);
            File tempFile = File.createTempFile("prefix", "extension", context.getCacheDir());
            FileUtils.writeByteArrayToFile(tempFile,plainData);
            BufferedWriter buf = new BufferedWriter(new FileWriter(tempFile, true));
            buf.append(message);
            buf.newLine();
            buf.close();
            byte[] bytes =  FileUtils.readFileToByteArray(tempFile);
            byte[] encodedBytes =  encode(bytes);

            FileUtils.writeByteArrayToFile(encryptedFile,encodedBytes);
            FileUtils.cleanDirectory(context.getCacheDir());


        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
    public void createNewEncryptedFileFromString(Path path, String message,Context context) throws IOException,Exception {
        File tempFile = File.createTempFile("prefix", "extension", context.getCacheDir());
        FileUtils.readFileToByteArray(tempFile);
        BufferedWriter buf = new BufferedWriter(new FileWriter(tempFile, true));
        buf.append(message);
        buf.newLine();
        buf.close();
        byte[] bytes = FileUtils.readFileToByteArray(tempFile);
        byte[] encodedBytes =  encode(bytes);
        File dest = path.toFile();
        dest.createNewFile();
        FileUtils.writeByteArrayToFile(dest,encodedBytes);
        FileUtils.cleanDirectory(context.getCacheDir());
    }

}
