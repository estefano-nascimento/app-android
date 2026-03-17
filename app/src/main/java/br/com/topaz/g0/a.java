package br.com.topaz.g0;

import android.graphics.Rect;
import br.com.topaz.heartbeat.utils.OFDException;
import com.dynatrace.android.agent.Global;
import com.google.mlkit.vision.text.Text;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    private final f a;

    public boolean b(Text text) {
        Iterator it = text.getTextBlocks().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Text.TextBlock) it.next()).getLines().iterator();
            while (it2.hasNext()) {
                if (((Text.Line) it2.next()).getText().contains("<")) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean a(String str) {
        try {
            String[] strArrA = a(Normalizer.normalize(str, Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "").toUpperCase().split(Global.NEWLINE));
            if (b(strArrA) && d(strArrA)) {
                return c(strArrA);
            }
            return false;
        } catch (Exception unused) {
            OFDException.a("209");
            return false;
        }
    }

    public boolean a(int i, int i2, int i3, int i4, float f, Text text) {
        Rect rectA = a(text);
        Rect rect = new Rect(i, i4, i2, i3);
        return rect.contains(rectA) && ((float) (rect.bottom - rectA.bottom)) <= ((float) this.a.k()) * f;
    }

    private boolean d(String[] strArr) {
        for (String str : strArr) {
            if (str.length() >= this.a.n() && str.length() <= this.a.l()) {
                return true;
            }
        }
        return false;
    }

    private boolean c(String[] strArr) {
        int i = 0;
        for (String str : strArr) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (str.charAt(i2) == '<') {
                    i++;
                }
            }
        }
        return i >= this.a.p();
    }

    private boolean b(String[] strArr) {
        return strArr.length >= this.a.o() && strArr.length <= this.a.m();
    }

    private String[] a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (str.contains("<")) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private Rect a(Text text) {
        Rect rect = new Rect(0, 0, 0, 0);
        Iterator it = text.getTextBlocks().iterator();
        while (it.hasNext()) {
            for (Text.Line line : ((Text.TextBlock) it.next()).getLines()) {
                if (line.getText().contains("<") && line.getBoundingBox().bottom > rect.bottom) {
                    rect = line.getBoundingBox();
                }
            }
        }
        return rect;
    }

    public a(f fVar) {
        this.a = fVar;
    }
}
