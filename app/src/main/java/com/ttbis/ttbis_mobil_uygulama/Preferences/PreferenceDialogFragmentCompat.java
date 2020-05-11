package com.ttbis.ttbis_mobil_uygulama.Preferences;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;

import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.R;

public class PreferenceDialogFragmentCompat extends androidx.preference.PreferenceDialogFragmentCompat {

    private final TextSizePreference preference;
    private EditText editText;
    private SeekBar seekBar;
    private int progressValue;

    private  PreferenceDialogFragmentCompat(TextSizePreference preference) {
        this.preference  = preference;
    }

    public static  PreferenceDialogFragmentCompat newInstance(TextSizePreference preference) {
        final PreferenceDialogFragmentCompat fragment = new PreferenceDialogFragmentCompat(preference);
        final Bundle bundle = new Bundle(1);
        bundle.putString(ARG_KEY, preference.getKey());
        fragment.setArguments(bundle);
        return fragment;
    }



    @Override
    public void onDialogClosed(boolean positiveResult) {
        if(positiveResult)
        preference.setPersistInt(progressValue);

    }

    @Override
    protected void onBindDialogView(View view) {
        editText =  view.findViewById(R.id.etTextSize);
        setEditTextSize(preference.getPersistInt());

        seekBar =  view.findViewById(R.id.seekBarTextsize);
        seekBar.setProgress(preference.getPersistInt());

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                setEditTextSize(progress);
                progressValue = progress;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    private void setEditTextSize(int progressValue){
        Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(progressValue);
        float deger  = (getResources().getDimension(R.dimen.text_medium_fix) / getResources().getDisplayMetrics().density);
        editText.setTextSize(TypedValue.COMPLEX_UNIT_DIP,deger*yaziBoyutu.getFontSize());
    }
}
