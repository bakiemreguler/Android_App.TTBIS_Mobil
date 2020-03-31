package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

public class FragmentAnasayfa extends Fragment {

    View view;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_anasayfa, container, false);
            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

}
