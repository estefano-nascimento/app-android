package br.com.topaz.heartbeat.ocr;

import android.graphics.Rect;
import br.com.topaz.f1.t;
import br.com.topaz.g0.f;
import br.com.topaz.heartbeat.ocr.c;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognizer;
import com.tencent.could.component.common.ai.clipphoto.ClipPhotoHolder;
import java.text.Normalizer;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b implements c, OnSuccessListener {
    private final TextRecognizer a;
    private final f b;
    private final br.com.topaz.g0.e c;
    private t d;
    private c.a e;
    private br.com.topaz.g0.c f;
    private int g;
    private int h;
    private int i;
    private int j;
    private br.com.topaz.g0.a n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11o;
    private int p;
    private int q;
    private int r;
    private float s;
    final int k = ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO;
    private int m = 0;
    private int l = 0;

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        try {
            b((Text) obj);
            if (this.f.i() && this.f.c() == 0 && this.f.b() == 0 && this.b.z()) {
                this.e.a(ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO, this.f);
                this.l = 0;
                this.m = 0;
                return;
            }
            if (this.f.c() == 0 && this.f.b() == 0 && this.c.a(this.f)) {
                this.e.a(ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO, this.f);
                this.l = 0;
                this.m = 0;
                return;
            }
            int i = this.l;
            this.l = i + 1;
            if (i <= 2) {
                c();
                b();
            } else {
                c();
                this.l = 0;
                this.m = 0;
                this.e.b(-48, this.f);
            }
        } catch (Exception unused) {
            this.l = 0;
            this.m = 0;
            this.e.b(-51, this.f);
        }
    }

    public boolean a(float f) {
        if (this.b.e()) {
            float fAbs = Math.abs(f) - Math.abs(this.m);
            if (Math.abs(fAbs) >= this.b.g() || (fAbs >= (-this.b.i()) && fAbs <= this.b.i())) {
                this.e.a(true);
                return true;
            }
            this.e.a(false);
            br.com.topaz.g0.c cVar = this.f;
            cVar.a(cVar.b() + 1);
        }
        return false;
    }

    @Override // br.com.topaz.heartbeat.ocr.c
    public void a(br.com.topaz.g0.c cVar, c.a aVar) {
        this.f = cVar;
        this.e = aVar;
        b();
    }

    @Override // br.com.topaz.heartbeat.ocr.c
    public void a(int i, int i2, int i3, int i4, float f) {
        this.f11o = i;
        this.p = i2;
        this.q = i3;
        this.r = i4;
        this.s = f;
    }

    private void c() {
        int i = this.m + 90;
        if (i == 270) {
            i = -90;
        }
        this.m = i;
        this.f.a(br.com.topaz.f1.c.a(this.f.e(), 90.0f));
    }

    private boolean b(String str) {
        String upperCase = Normalizer.normalize(str, Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "").toUpperCase();
        try {
            for (br.com.topaz.g0.d dVar : this.b.r()) {
                if (dVar.a() > 0) {
                    for (String str2 : dVar.b()) {
                        if ((this.b.h().c() && str2.length() >= this.b.h().b() && this.d.a(upperCase.toCharArray(), str2.toCharArray()) <= this.b.h().a()) || upperCase.contains(str2.toUpperCase())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private void b(Text text) {
        this.f.b(a(text));
        if (!this.n.b(text) || !this.b.z()) {
            a(text.getText());
            return;
        }
        this.f.c(true);
        if (this.n.a(text.getText())) {
            if (this.f.b() != 0) {
                this.e.a(false);
                return;
            } else if (this.n.a(this.f11o, this.q, this.r, this.p, this.s, text)) {
                this.f.a(true);
                this.e.a(true);
                return;
            }
        }
        this.e.b(false);
    }

    private void b() {
        InputImage inputImageFromBitmap = InputImage.fromBitmap(this.f.e(), 0);
        a();
        this.a.process(inputImageFromBitmap).addOnSuccessListener(this).addOnFailureListener(new a());
    }

    private boolean a(Rect rect) {
        return rect.bottom > this.h || rect.right > this.g || rect.left < this.i || rect.top < this.j;
    }

    private void a(String str) {
        String upperCase = Normalizer.normalize(str, Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "").toUpperCase();
        try {
            for (br.com.topaz.g0.d dVar : this.b.r()) {
                if (dVar.a() > 0) {
                    int i = 0;
                    for (String str2 : dVar.b()) {
                        if ((this.b.h().c() && str2.length() >= this.b.h().b() && this.d.a(upperCase.toCharArray(), str2.toCharArray()) <= this.b.h().a()) || upperCase.contains(str2.toUpperCase())) {
                            i++;
                        }
                    }
                    this.f.d().put(dVar.c(), Integer.valueOf(i));
                }
            }
        } catch (Exception unused) {
        }
    }

    private void a() {
        float fB = this.b.b() / 100.0f;
        this.i = (int) (this.f.e().getWidth() * fB);
        this.j = (int) (this.f.e().getHeight() * fB);
        this.g = this.f.e().getWidth() - this.i;
        this.h = this.f.e().getHeight() - this.j;
    }

    class a implements OnFailureListener {
        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            c.a aVar;
            br.com.topaz.g0.c cVar;
            int i;
            if (exc instanceof MlKitException) {
                aVar = b.this.e;
                cVar = b.this.f;
                i = -50;
            } else {
                aVar = b.this.e;
                cVar = b.this.f;
                i = -51;
            }
            aVar.b(i, cVar);
        }

        a() {
        }
    }

    private String a(Text text) {
        try {
            JSONObject jSONObject = new JSONObject();
            List textBlocks = text.getTextBlocks();
            JSONArray jSONArray = new JSONArray();
            float confidence = 0.0f;
            int i = 0;
            for (int i2 = 0; i2 < textBlocks.size(); i2++) {
                JSONObject jSONObject2 = new JSONObject();
                Text.TextBlock textBlock = (Text.TextBlock) textBlocks.get(i2);
                jSONObject2.put("t", textBlock.getText());
                Rect boundingBox = textBlock.getBoundingBox();
                if (boundingBox != null) {
                    jSONObject2.put("b", boundingBox.bottom);
                    jSONObject2.put("l", boundingBox.left);
                    jSONObject2.put("u", boundingBox.top);
                    jSONObject2.put("r", boundingBox.right);
                    jSONArray.put(jSONObject2);
                    for (Text.Line line : textBlock.getLines()) {
                        for (Text.Element element : line.getElements()) {
                            if (b(element.getText()) || this.f.i()) {
                                if (a(element.getBoundingBox())) {
                                    br.com.topaz.g0.c cVar = this.f;
                                    cVar.b(cVar.c() + 1);
                                }
                                if (a(line.getAngle())) {
                                    i++;
                                    confidence += element.getConfidence();
                                }
                            }
                        }
                    }
                }
            }
            if (confidence > 0.0f && i > 0) {
                float f = (confidence / i) * 100.0f;
                this.f.c((int) (f <= 100.0f ? f : 100.0f));
            }
            jSONObject.put("tbs", jSONArray);
            jSONObject.put("type", "fb");
            jSONObject.put("hb", "4.31.0.1579451");
            jSONObject.put(TtmlNode.TAG_P, EventMetricsAggregator.TECHNOLOGY_TYPE);
            return jSONObject.toString();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("{\"error\": \"");
            sb.append(e.getMessage());
            sb.append("\"}");
            return sb.toString();
        }
    }

    public b(f fVar, br.com.topaz.g0.e eVar, t tVar, br.com.topaz.g0.a aVar, TextRecognizer textRecognizer) {
        this.a = textRecognizer;
        this.b = fVar;
        this.c = eVar;
        this.d = tVar;
        this.n = aVar;
    }
}
