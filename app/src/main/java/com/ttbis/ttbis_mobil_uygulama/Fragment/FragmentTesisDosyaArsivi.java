package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.HeaderViewListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetay;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterEvrakListesi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterIndirilebilirEvrakListesi;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.EvrakFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.EvrakDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.EvrakDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class FragmentTesisDosyaArsivi extends Fragment {

    //region Tanımlamalar

    EvrakDatabase evrakDatabase;
    ListView listDosyalar;
    ListView listIndirilebilirDosyalar;
    RelativeLayout layoutOnizleme;
    RelativeLayout layoutListe;
    RelativeLayout layoutIndirilebilirDosyalar;
    Button btnDosyalariIndir;
    com.github.barteksc.pdfviewer.PDFView pdfOnizleme;

    View view;
    ViewGroup headerView;
    ViewGroup headerViewIndirilebilirDosyalar;
    TextView txtDosyaAciklama;

    AlertDialog dialogLoading = null;
    View progressView = null;

    TextView txtTesisAdiBaslik;
    Tesis tesisBilgisi;

    //endregion

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_tesis_dosya_arsivi, container, false);

            InitializeComponents();
            EvrakListele();

            listDosyalar.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                    EvrakDTO selectedEvrakBilgisi = (EvrakDTO) adapterView.getItemAtPosition(i);
                    DosyaOnizleme(selectedEvrakBilgisi);
                }
            });

            listIndirilebilirDosyalar.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View item,int position, long id) {

                    EvrakDTO evrakDTO = (EvrakDTO) listIndirilebilirDosyalar.getItemAtPosition(position);
                    evrakDTO.toggleChecked();
                    AdapterIndirilebilirEvrakListesi.EvrakViewHolder viewHolder = (AdapterIndirilebilirEvrakListesi.EvrakViewHolder) item.getTag();
                    viewHolder.getChkSecenek().setChecked(evrakDTO.isChecked());

                }
            });

            btnDosyalariIndir.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    new SecilenDosyalariIndir().execute();
                }
            });

            txtTesisAdiBaslik.setText(WordUtils.capitalizeFully(tesisBilgisi.getTesisAdi()) + " (" + tesisBilgisi.getBelgeNo() + ")");
            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    private void InitializeComponents(){

        try{
            evrakDatabase = new EvrakDatabase(getActivity().getApplicationContext());
            listDosyalar = view.findViewById(R.id.listDosyalar);
            listIndirilebilirDosyalar = view.findViewById(R.id.listIndirilebilirDosyalar);
            layoutOnizleme = view.findViewById(R.id.layoutOnizleme);
            layoutListe = view.findViewById(R.id.layoutListe);
            layoutIndirilebilirDosyalar = view.findViewById(R.id.layoutIndirilebilirDosyalar);
            pdfOnizleme = view.findViewById(R.id.pdfOnizleme);
            txtDosyaAciklama = view.findViewById(R.id.txtDosyaAciklama);
            btnDosyalariIndir = view.findViewById(R.id.btnDosyalariIndir);
            txtTesisAdiBaslik = view.findViewById(R.id.txtTesisAdiBaslik);

            ActivityTesisDetay activityTesisDetay = (ActivityTesisDetay) getActivity();
            tesisBilgisi = activityTesisDetay.tesisBilgisi;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void EvrakListele() {
        
        try{
            List<EvrakDTO> evrakDTOList = evrakDatabase.SelectEvrakListesiByTesisId(tesisBilgisi.getTesisId());
            if(evrakDTOList != null && evrakDTOList.size() > 0){
                if(headerView == null){
                    headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_dosya_arsivi_header, listDosyalar, false);
                    listDosyalar.addHeaderView(headerView);
                }

                AdapterEvrakListesi adapter = new AdapterEvrakListesi(getActivity(), evrakDTOList);
                listDosyalar.setAdapter(adapter);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }
        
    }

    public void DosyaListesiGoster(View view){
        layoutListe.setVisibility(View.VISIBLE);
        layoutOnizleme.setVisibility(View.INVISIBLE);
        layoutIndirilebilirDosyalar.setVisibility(View.INVISIBLE);
    }

    public void IndirilebilirDosyalar(View view){

        new GetIceriksizDosyaListesi().execute();

    }

    public void DosyaOnizleme(EvrakDTO evrakDTO){

        try{
            byte[] bytes = new byte[evrakDTO.Boyut];

            String folder = getActivity().getApplicationContext().getFilesDir() + File.separator + Enums.EVRAK_FILE_PATH;
            File subFolder = new File(folder);

            FileInputStream outputStream = new FileInputStream(new File(subFolder, evrakDTO.DosyaYolu));

            outputStream.read(bytes);
            outputStream.close();

            pdfOnizleme.fromBytes(bytes)
                    .enableSwipe(true)
                    .swipeHorizontal(false)
                    .enableDoubletap(true)
                    .defaultPage(0)
                    .spacing(0)
                    .pageFitPolicy(FitPolicy.WIDTH)
                    .load();

            txtDosyaAciklama.setText(Html.fromHtml("<b>" + evrakDTO.EvrakTipi + "</b> | " + evrakDTO.TesisAdi));

            layoutListe.setVisibility(View.INVISIBLE);
            layoutOnizleme.setVisibility(View.VISIBLE);
            layoutIndirilebilirDosyalar.setVisibility(View.INVISIBLE);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public List<Integer> GetCheckedItems(){

        try{
            HeaderViewListAdapter Hadapter = (HeaderViewListAdapter) listIndirilebilirDosyalar.getAdapter();
            AdapterIndirilebilirEvrakListesi Myadapter = (AdapterIndirilebilirEvrakListesi) Hadapter.getWrappedAdapter();
            List<EvrakDTO> evrakDTOList = (List<EvrakDTO>) Myadapter.onRetainCustomNonConfigurationInstance();
            List<Integer> evrakIds = new ArrayList<>();

            for(int i=0; i<evrakDTOList.size(); i++){
                if(evrakDTOList.get(i).isChecked())
                    evrakIds.add(evrakDTOList.get(i).EvrakId);
            }

            return evrakIds;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    class GetIceriksizDosyaListesi extends AsyncTask<Void, Void, AdapterIndirilebilirEvrakListesi> {

        @Override
        protected void onPreExecute() {

        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected AdapterIndirilebilirEvrakListesi doInBackground(Void... voids) {

            try{

                List<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("otelId", String.valueOf(tesisBilgisi.getTesisId())));
                ApiResult apiResult = ApiFunctions.DoHttpGet(getActivity().getApplicationContext(), Enums.VARAKA_GET_EVRAK_LISTESI_ICERIKSIZ_URL, params);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    List<Evrak> evrakList = EvrakFunctions.GetEvrakListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
                    List<EvrakDTO> evrakDtoList =  evrakDatabase.GetIndirilebilirEvraklarDto(evrakList);
                    AdapterIndirilebilirEvrakListesi adapterEvrakListesi = new AdapterIndirilebilirEvrakListesi(getActivity(), evrakDtoList);
                    return adapterEvrakListesi;

                }
                else{
                    return null;
                }

            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
                return null;
            }

        }

        @Override
        protected void onPostExecute(AdapterIndirilebilirEvrakListesi adapterEvrakListesi) {

            if(adapterEvrakListesi != null){

                if(headerViewIndirilebilirDosyalar == null){
                    headerViewIndirilebilirDosyalar = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_indirilebilir_dosya_arsivi_header, listIndirilebilirDosyalar, false);
                    listIndirilebilirDosyalar.addHeaderView(headerViewIndirilebilirDosyalar);
                }
                listIndirilebilirDosyalar.setAdapter(adapterEvrakListesi);

                layoutListe.setVisibility(View.INVISIBLE);
                layoutOnizleme.setVisibility(View.INVISIBLE);
                layoutIndirilebilirDosyalar.setVisibility(View.VISIBLE);
            }
            else{

            }

        }

    }

    class SecilenDosyalariIndir extends AsyncTask<Void, Void, ApiResult> {

        List<Integer> evrakIds = new ArrayList<>();

        @Override
        protected void onPreExecute() {
            LoadingStart("Evraklar Aktarılıyor...");
            evrakIds = GetCheckedItems();
        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected ApiResult doInBackground(Void... voids) {

            return ApiFunctions.DoHttpPost(getActivity().getApplicationContext(), Enums.VARAKA_POST_EVRAK_LISTESI_URL, evrakIds);

        }

        @Override
        protected void onPostExecute(ApiResult result) {

            try {

                if(result.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    List<Evrak> evrakList = EvrakFunctions.GetEvrakListFromJson(getActivity().getApplicationContext(), result.jsonObject);
                    if(evrakDatabase.EvrakEkle(evrakList)){
                        layoutListe.setVisibility(View.VISIBLE);
                        layoutOnizleme.setVisibility(View.INVISIBLE);
                        layoutIndirilebilirDosyalar.setVisibility(View.INVISIBLE);

                        EvrakListele();
                    }
                    else {
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), getActivity());
                    }

                }
                else{
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), getActivity());
                }

            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), getActivity());
            }
            finally {
                LoadingEnd();
            }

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
