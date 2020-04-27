package com.ttbis.ttbis_mobil_uygulama.Preferences;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;

import androidx.annotation.Nullable;
import androidx.preference.DialogPreference;
import androidx.preference.PreferenceViewHolder;

import com.ttbis.ttbis_mobil_uygulama.R;

public class TextSizePreference extends DialogPreference {
    private EditText editText;
    private SeekBar seekBar;
    private int progressValue = 0;
    public TextSizePreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        setDialogLayoutResource(R.layout.preference_text_size);
        setPositiveButtonText(R.string.tamam);
        setNegativeButtonText(R.string.iptal);



    }
    @Override
    protected void onSetInitialValue(@Nullable Object defaultValue) {
            progressValue = getPersistedInt(0);
    }
    public void setPersistInt(int deger){
        persistInt(deger);
    }
    public int getPersistInt(){
        return getPersistedInt(0);
    }
}

