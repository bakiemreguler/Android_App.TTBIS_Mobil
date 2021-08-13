package com.ttbis.ttbis_mobil_uygulama.Helper;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.FontFactoryImp;
import com.itextpdf.text.pdf.BaseFont;

public class CustomHtmlFontImp extends FontFactoryImp {
    @Override
    public Font getFont(String fontname, String encoding, boolean embedded, float size, int style, BaseColor color, boolean cached) {
        return FontFactory.getFont("/res/font/fontregular.ttf", "cp1250", BaseFont.NOT_EMBEDDED, size, style, color, cached);
    }
}
