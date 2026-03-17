package br.com.topaz.g0;

import android.content.Context;
import br.com.topaz.f1.t;
import br.com.topaz.heartbeat.OFDOCR;
import br.com.topaz.heartbeat.ocr.Processor;
import br.com.topaz.heartbeat.telemetry.TelemetryOCRPresenter;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class g {

    public static class a extends Exception {
    }

    public static class b extends Exception {
    }

    public static Processor a(Context context, HashMap<String, Object> map, OFDOCR.OFDOCRResponseCallback oFDOCRResponseCallback, TelemetryOCRPresenter telemetryOCRPresenter, AtomicBoolean atomicBoolean) throws Exception {
        p pVarA = q.a(context);
        OFDException oFDException = new OFDException(pVarA);
        try {
            f fVarM = pVarA.l().M();
            if (fVarM == null) {
                throw new a();
            }
            if (!fVarM.x()) {
                throw new b();
            }
            br.com.topaz.heartbeat.ocr.e eVarA = h.a(context, fVarM, map, oFDException, telemetryOCRPresenter);
            br.com.topaz.heartbeat.ocr.c aVar = new br.com.topaz.heartbeat.ocr.a(eVarA);
            if (fVarM.w()) {
                aVar = new br.com.topaz.heartbeat.ocr.d(fVarM, new br.com.topaz.heartbeat.ocr.b(fVarM, new e(fVarM), new t(), new br.com.topaz.g0.a(fVarM), TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)), eVarA, map, oFDOCRResponseCallback);
            }
            return new Processor(aVar, eVarA, oFDOCRResponseCallback, atomicBoolean);
        } catch (a e) {
            throw e;
        } catch (b e2) {
            throw e2;
        } catch (IOException e3) {
            e = e3;
            oFDException.b(e, "087");
            throw e;
        } catch (JSONException e4) {
            e = e4;
            oFDException.b(e, "087");
            throw e;
        } catch (Exception e5) {
            oFDException.b(e5, "089");
            throw e5;
        }
    }
}
