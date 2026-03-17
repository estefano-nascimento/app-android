package com.tencent.could.component.common.ai.net;

import android.os.Handler;
import android.os.Looper;
import com.tencent.could.component.common.ai.utils.GZipUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes10.dex */
public class JsonCallBackListener implements CallBackListener {
    public IJsonDataListener a;
    public Handler b = new Handler(Looper.getMainLooper());

    public JsonCallBackListener(IJsonDataListener iJsonDataListener) {
        this.a = iJsonDataListener;
    }

    public String inputGzipConvertToString(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bArr = new byte[4096];
            } finally {
            }
        } catch (IOException e) {
            TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
            StringBuilder sb = new StringBuilder("Gzip ConvertToString error! ");
            sb.append(e.getMessage());
            txNetWorkHelper.logError("JsonCallBackListener", sb.toString());
            return null;
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                String strUncompressToString = GZipUtils.uncompressToString(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.close();
                return strUncompressToString;
            }
            byteArrayOutputStream.write(bArr, 0, i);
            TxNetWorkHelper txNetWorkHelper2 = TxNetWorkHelper.getInstance();
            StringBuilder sb2 = new StringBuilder("Gzip ConvertToString error! ");
            sb2.append(e.getMessage());
            txNetWorkHelper2.logError("JsonCallBackListener", sb2.toString());
            return null;
        }
    }

    public String inputStreamConvertToString(InputStream inputStream) {
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (IOException e) {
            TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
            StringBuilder sb2 = new StringBuilder("ConvertToString error! ");
            sb2.append(e.getMessage());
            txNetWorkHelper.logError("JsonCallBackListener", sb2.toString());
            return null;
        }
    }

    @Override // com.tencent.could.component.common.ai.net.CallBackListener
    public void onFailed(final String str) {
        this.b.post(new Runnable() { // from class: com.tencent.could.component.common.ai.net.JsonCallBackListener.3
            @Override // java.lang.Runnable
            public void run() {
                IJsonDataListener iJsonDataListener = JsonCallBackListener.this.a;
                if (iJsonDataListener != null) {
                    iJsonDataListener.onFailed(str);
                    JsonCallBackListener.this.cleanListener();
                }
            }
        });
    }

    @Override // com.tencent.could.component.common.ai.net.CallBackListener
    public void onSuccess(InputStream inputStream, boolean z) {
        final String strInputGzipConvertToString = z ? inputGzipConvertToString(inputStream) : inputStreamConvertToString(inputStream);
        TxNetWorkHelper.getInstance().logDebug("JsonCallBackListener", "get finalResult string!");
        this.b.post(new Runnable() { // from class: com.tencent.could.component.common.ai.net.JsonCallBackListener.1
            @Override // java.lang.Runnable
            public void run() {
                IJsonDataListener iJsonDataListener = JsonCallBackListener.this.a;
                if (iJsonDataListener != null) {
                    iJsonDataListener.onSuccess(strInputGzipConvertToString);
                    JsonCallBackListener.this.cleanListener();
                }
            }
        });
    }

    @Override // com.tencent.could.component.common.ai.net.CallBackListener
    public void onSuccess(final String str) {
        this.b.post(new Runnable() { // from class: com.tencent.could.component.common.ai.net.JsonCallBackListener.2
            @Override // java.lang.Runnable
            public void run() {
                IJsonDataListener iJsonDataListener = JsonCallBackListener.this.a;
                if (iJsonDataListener != null) {
                    iJsonDataListener.onSuccess(str);
                    JsonCallBackListener.this.cleanListener();
                }
            }
        });
    }

    @Override // com.tencent.could.component.common.ai.net.CallBackListener
    public void cleanListener() {
        if (this.a != null) {
            this.a = null;
        }
    }
}
