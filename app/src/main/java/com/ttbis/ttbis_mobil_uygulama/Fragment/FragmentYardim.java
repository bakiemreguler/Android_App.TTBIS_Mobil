package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;


import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.io.BufferedInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

public class FragmentYardim extends Fragment {

    View view;
    EditText edtKonu;
    EditText edtIcerik;
    Button btnMesajGonder;

    AlertDialog dialogLoading = null;
    View progressView = null;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_yardim, container, false);
            edtKonu = view.findViewById(R.id.edtKonu);
            edtIcerik = view.findViewById(R.id.edtIcerik);
            btnMesajGonder = view.findViewById(R.id.btnMesajGonder);

            btnMesajGonder.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if(ValidationHelper.IsInternetConnectionExist(getContext()))
                        new SendMailTask().execute();
                    else
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getContext().getResources().getString(R.string.no_internet_connection), getActivity());

                }
            });

            return view;
        }
        catch (Exception ex){

            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    class SendMailTask extends AsyncTask<Void, Boolean, Boolean> {

        private Boolean isSent;

        String konu = "";
        String icerik = "";

        @Override
        protected void onPreExecute() {
            LoadingStart("Mesajınız Gönderiliyor...");
            konu = edtKonu.getText().toString();
            icerik = edtIcerik.getText().toString();
            FileHelper.ZipLogFile(getContext());
        }

        protected Boolean doInBackground(Void... Params) {

            try {
                File folderApp = new File(getActivity().getApplicationContext().getFilesDir(), Enums.LOG_FILE_PATH);
                File logZipFile = new File(folderApp, Enums.LOG_ZIP_NAME);

                Properties props = new Properties();
                props.put("mail.smtp.auth", "true");
                props.put("mail.smtp.starttls.enable", "true");
                props.put("mail.smtp.host", "smtp.live.com");
                props.put("mail.smtp.port", "587");

                Session session = Session.getInstance(props,
                        new javax.mail.Authenticator() {
                            protected PasswordAuthentication getPasswordAuthentication() {
                                return new PasswordAuthentication(Enums.MAIL_USERNAME, Enums.MAIL_PASSWORD);
                            }
                        });

                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(Enums.MAIL_USERNAME));
                message.setRecipients(Message.RecipientType.TO,InternetAddress.parse("bakiemreguler@gmail.com"));
                message.setSubject(konu);

                BodyPart messageBodyPart = new MimeBodyPart();
                messageBodyPart.setText(icerik);
                Multipart multipart = new MimeMultipart();
                multipart.addBodyPart(messageBodyPart);

                messageBodyPart = new MimeBodyPart();
                String filename = logZipFile.getAbsolutePath();
                DataSource source = new FileDataSource(filename);
                messageBodyPart.setDataHandler(new DataHandler(source));

                String adSoyadKullanici = "";
                if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                    adSoyadKullanici = SessionUser.kullaniciBilgisi.getAd().trim() + "_" + SessionUser.kullaniciBilgisi.getSoyad().trim();
                else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                    adSoyadKullanici = SessionUser.sektorTemsilcisiBilgisi.getAd().trim() + "_" + SessionUser.sektorTemsilcisiBilgisi.getSoyad().trim();

                String fileNameSet = "mobil_logs_" + adSoyadKullanici + ".zip";

                messageBodyPart.setFileName(fileNameSet);
                multipart.addBodyPart(messageBodyPart);

                message.setContent(multipart);

                Transport.send(message);
                return true;

            }
            catch (Exception ex)
            {
                LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
                return false;
            }

        }

        protected void onPostExecute(Boolean result) {
            if(result){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.SUCCESS, "Mesajınız Gönderildi, Teşekkür Ederiz.", getActivity());
            }
            else{
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getContext().getResources().getString(R.string.bir_hata_olustu), getActivity());
            }
            LoadingEnd();
        }

    }

    //region Loading Metotları

    public void LoadingStart(String text){
        dialogLoading = new AlertDialog.Builder(getActivity()).create();
        LayoutInflater layoutInflater = getLayoutInflater();
        progressView = layoutInflater.inflate(R.layout.layout_dialog_loading, null);

        if(!text.trim().isEmpty()){
            TextView txtInfo = (TextView) progressView.findViewById(R.id.txtProgress_login);
            txtInfo.setText(text);
        }

        dialogLoading.setView(progressView);
        dialogLoading.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogLoading.setCancelable(false);
        dialogLoading.setCanceledOnTouchOutside(false);
        dialogLoading.show();
    }

    public void LoadingEnd(){
        if(progressView != null){
            dialogLoading.dismiss();
        }
    }

    //endregion

}
