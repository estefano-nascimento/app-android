package br.com.topaz.f1;

import android.util.Base64;
import br.com.topaz.heartbeat.utils.OFDException;
import com.google.gson.Gson;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;

/* JADX INFO: loaded from: classes2.dex */
public class s {
    private OFDException a;
    private Gson b = new Gson();

    public String c(Object obj) {
        try {
            return Base64.encodeToString(a(obj).getBytes(), 2);
        } catch (Exception e) {
            this.a.b(e, "091");
            return "";
        }
    }

    public String b(Object obj) {
        try {
            return a(obj);
        } catch (Exception e) {
            this.a.b(e, "220");
            return "";
        }
    }

    public <T> T b(String str, Class<T> cls) {
        Object objA;
        try {
            objA = a(str);
        } catch (Exception unused) {
            objA = null;
        }
        try {
            return cls.cast(objA);
        } catch (Exception unused2) {
            try {
                objA = a(new String(Base64.decode(str, 2)), cls);
            } catch (Exception e) {
                this.a.b(e, "091");
            }
            return cls.cast(objA);
        }
    }

    private String a(Object obj) {
        return this.b.toJson(obj);
    }

    class a extends ObjectInputStream {
        @Override // java.io.ObjectInputStream
        protected ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass classDescriptor = super.readClassDescriptor();
            String name = classDescriptor.getName();
            return name.contains("br.com.dnofd.heartbeat") ? ObjectStreamClass.lookup(Class.forName(name.replace("br.com.dnofd.heartbeat", "br.com.topaz.heartbeat"))) : classDescriptor;
        }

        public a(InputStream inputStream) {
            super(inputStream);
        }
    }

    private <T> T a(String str, Class<T> cls) {
        return (T) this.b.fromJson(str, (Class) cls);
    }

    private Object a(String str) throws ClassNotFoundException, IOException {
        a aVar = new a(new ByteArrayInputStream(Base64.decode(str, 2)));
        Object object = aVar.readObject();
        aVar.close();
        return object;
    }

    public s(OFDException oFDException) {
        this.a = oFDException;
    }
}
