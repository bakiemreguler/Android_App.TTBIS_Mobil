package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;

import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Preferences.PreferenceDialogFragmentCompat;
import com.ttbis.ttbis_mobil_uygulama.Preferences.TextSizePreference;
import com.ttbis.ttbis_mobil_uygulama.R;

public class FragmentAyarlar extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        addPreferencesFromResource(R.xml.ayarlar);
    }
    @Override
    public void onDisplayPreferenceDialog(Preference preference) {
        if (preference instanceof TextSizePreference) {
            DialogFragment dialogFragment = PreferenceDialogFragmentCompat.newInstance((TextSizePreference) preference);
            dialogFragment.setTargetFragment(this, 0);
            dialogFragment.show(getFragmentManager(), null);
        } else super.onDisplayPreferenceDialog(preference);
    }


}
