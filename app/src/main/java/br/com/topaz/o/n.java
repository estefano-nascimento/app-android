package br.com.topaz.o;

import android.content.Context;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    private final Context a;

    public void c(String str) {
        br.com.topaz.f1.j.a(str);
        this.a.deleteFile(str);
    }

    public byte[] b(String str) {
        byte[] bArrB;
        synchronized (this) {
            if (br.com.topaz.f1.j.c(str)) {
                bArrB = br.com.topaz.f1.j.b(str);
            } else {
                FileInputStream fileInputStreamOpenFileInput = this.a.openFileInput(str);
                int iAvailable = fileInputStreamOpenFileInput.available();
                bArrB = new byte[iAvailable];
                if (fileInputStreamOpenFileInput.read(bArrB) != iAvailable) {
                    bArrB = new byte[0];
                }
                fileInputStreamOpenFileInput.close();
                br.com.topaz.f1.j.a(str, bArrB);
            }
        }
        return bArrB;
    }

    public boolean a(String str) {
        return this.a.getFileStreamPath(str).exists();
    }

    public void a(String str, byte[] bArr) {
        synchronized (this) {
            br.com.topaz.f1.j.a(str, bArr);
            FileOutputStream fileOutputStreamOpenFileOutput = this.a.openFileOutput(str, 0);
            fileOutputStreamOpenFileOutput.write(bArr);
            fileOutputStreamOpenFileOutput.close();
        }
    }

    public List<Map<String, String>> a(List<String> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        File filesDir = this.a.getFilesDir();
        if (list.size() > 0 && filesDir.exists()) {
            a(filesDir, list, "f", arrayList);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.getFilesDir().getParent());
        sb.append("/shared_prefs/");
        File file = new File(sb.toString());
        if (list2.size() > 0 && file.exists()) {
            a(file, list2, TtmlNode.TAG_P, arrayList);
        }
        return arrayList;
    }

    private void a(File file, List<String> list, String str, List<Map<String, String>> list2) {
        for (String str2 : file.list()) {
            if (list.contains(str2)) {
                File file2 = new File(file, str2);
                if (file2.exists()) {
                    list2.add(a(str2, file2.lastModified(), str));
                }
            }
        }
    }

    private HashMap<String, String> a(String str, long j, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put("f", str);
        map.put("t", str2);
        StringBuilder sb = new StringBuilder("");
        sb.append(j);
        map.put("m", sb.toString());
        return map;
    }

    public n(Context context) {
        this.a = context;
    }
}
