package br.com.topaz.e1;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import br.com.topaz.f1.m;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.j0.d;
import com.google.android.gms.common.internal.AccountType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final String[] c = {"_id", "display_name", "has_phone_number", "contact_last_updated_timestamp"};
    private Context a;
    private OFDException b;

    public br.com.topaz.heartbeat.userinfo.a b() {
        try {
            ArrayList arrayList = new ArrayList();
            Account[] accountsByType = AccountManager.get(this.a).getAccountsByType(AccountType.GOOGLE);
            if (accountsByType.length <= 0) {
                return null;
            }
            for (Account account : accountsByType) {
                arrayList.add(account.name);
            }
            return new br.com.topaz.heartbeat.userinfo.a(arrayList);
        } catch (Exception e) {
            this.b.b(e, "153");
            return null;
        }
    }

    public HashMap<String, br.com.topaz.j0.a> a() {
        if (new m(this.a).b()) {
            try {
                d dVar = new d();
                ContentResolver contentResolver = this.a.getContentResolver();
                Cursor cursorQuery = contentResolver.query(ContactsContract.Contacts.CONTENT_URI, c, null, null, "display_name ASC");
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_id"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("display_name"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("contact_last_updated_timestamp"));
                        a aVar = new a();
                        aVar.a(string2);
                        aVar.c(string3);
                        if (cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("has_phone_number")) > 0) {
                            Cursor cursorQuery2 = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id = ?", new String[]{string}, "data1 ASC");
                            if (cursorQuery2 != null && cursorQuery2.getCount() > 0) {
                                if (cursorQuery2.moveToNext()) {
                                    aVar.b(cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow("data1")));
                                }
                                cursorQuery2.close();
                            }
                            dVar.a(aVar);
                        }
                    }
                    cursorQuery.close();
                }
                Iterator<Map.Entry<String, br.com.topaz.j0.a>> it = dVar.b().entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().a() < 2) {
                        it.remove();
                    }
                }
                return dVar.b();
            } catch (Exception e) {
                this.b.b(e, "154");
            }
        }
        return new HashMap<>();
    }

    public b(Context context, OFDException oFDException) {
        this.a = context;
        this.b = oFDException;
    }
}
