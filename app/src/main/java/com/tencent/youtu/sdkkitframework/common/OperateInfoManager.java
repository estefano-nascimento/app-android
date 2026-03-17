package com.tencent.youtu.sdkkitframework.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class OperateInfoManager {
    public static OperateInfoManager c = new OperateInfoManager();
    public Map<String, Object> a = new HashMap();
    public List<Long> b = new ArrayList();

    public String conservationVideoErrorData(String str, Integer num) {
        HashMap map = new HashMap();
        map.put("event_id", "conservation_video_message");
        map.put("info", str);
        map.put("value", Integer.valueOf(num.intValue() == 400104 ? 1 : 0));
        map.put("Done", 1);
        return new JSONObject(map).toString();
    }

    public String makePackUseTime() {
        long jLongValue;
        HashMap map = new HashMap();
        map.put("event_id", "MakePackUseTime");
        map.put("Done", 1);
        map.put("info", "");
        List<Long> list = this.b;
        if (list != null) {
            Iterator<Long> it = list.iterator();
            jLongValue = 0;
            while (it.hasNext()) {
                jLongValue += it.next().longValue();
            }
            this.b.clear();
        } else {
            jLongValue = 0;
        }
        if (jLongValue == 0) {
            return null;
        }
        map.put("value", Long.valueOf(jLongValue));
        return new JSONObject(map).toString();
    }

    public void setCatchErrorData(String str) {
        if (!this.a.containsKey("info")) {
            this.a.put("info", new ArrayList());
        }
        ((ArrayList) this.a.get("info")).add(str);
    }

    public void setPackUseTime(long j) {
        this.b.add(Long.valueOf(j));
    }

    public void clear() {
        Map<String, Object> map = this.a;
        if (map != null) {
            map.clear();
        }
        List<Long> list = this.b;
        if (list != null) {
            list.clear();
        }
    }

    public String makeCatchErrorData() {
        if (this.a == null) {
            this.a = new HashMap();
        }
        ArrayList arrayList = this.a.containsKey("info") ? (ArrayList) this.a.get("info") : new ArrayList();
        this.a.put("info", arrayList.toString());
        this.a.put("value", Integer.valueOf(arrayList.size() == 0 ? 0 : 1));
        this.a.put("event_id", "YTCatchError");
        this.a.put("Done", 1);
        JSONObject jSONObject = new JSONObject(this.a);
        this.a.clear();
        return jSONObject.toString();
    }

    public static OperateInfoManager getInstance() {
        return c;
    }
}
