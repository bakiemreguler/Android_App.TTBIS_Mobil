package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.ttbis.ttbis_mobil_uygulama.R;

public class FragmentKilavuz extends FragmentBase {

    View view;
    com.github.barteksc.pdfviewer.PDFView pdfOnizleme;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.layout_fragment_kilavuz, container, false);
        pdfOnizleme = view.findViewById(R.id.pdfOnizleme);

        try {
            pdfOnizleme.fromAsset("kilavuz.pdf")
                    .enableSwipe(true)
                    .swipeHorizontal(true)
                    .enableDoubletap(true)
                    .defaultPage(0)
                    .spacing(0)
                    .pageFitPolicy(FitPolicy.WIDTH)
                    .load();
        }
        catch (Exception ex){
            int a=4;
        }

        return view;

    }
}
