package br.com.topaz.y;

import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.face.Face;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    private final transient int a;

    @SerializedName("d")
    private final ArrayList<a> b = new ArrayList<>();

    public void a(List<Face> list, int i, boolean z) {
        if (list.size() == 0) {
            this.b.add(new a(i));
            return;
        }
        Iterator<Face> it = list.iterator();
        while (it.hasNext()) {
            this.b.add(new a(it.next(), i, z));
            if (this.b.size() > this.a) {
                int i2 = 0;
                while (true) {
                    if (i2 <= this.b.size()) {
                        if (!this.b.get(i2).a()) {
                            this.b.remove(i2);
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                }
            }
        }
    }

    public b(int i) {
        this.a = i;
    }
}
