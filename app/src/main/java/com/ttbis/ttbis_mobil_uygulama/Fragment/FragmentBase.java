package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.ActivityLogin;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

public class FragmentBase extends Fragment {

    AlertDialog dialogLoading = null;
    View progressView = null;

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

    public boolean KontrolSession(){

        try{
            if(SessionUser.kullaniciTipi == null){
                startActivity(new Intent(getActivity(), ActivityLogin.class));
                return true;
            }

            return false;
        }
        catch (Exception ex){
            return false;
        }
    }

}
