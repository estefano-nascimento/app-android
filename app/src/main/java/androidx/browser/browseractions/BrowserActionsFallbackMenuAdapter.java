package androidx.browser.browseractions;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.browser.R;
import androidx.core.content.res.ResourcesCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
class BrowserActionsFallbackMenuAdapter extends BaseAdapter {
    private final List<BrowserActionItem> FlutterError;
    private final Context IsEnabledMessageCompanion;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.FlutterError.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.FlutterError.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        final ViewHolderItem viewHolderItem;
        BrowserActionItem browserActionItem = this.FlutterError.get(i);
        if (view == null) {
            view = LayoutInflater.from(this.IsEnabledMessageCompanion).inflate(R.layout.IsEnabledMessage, (ViewGroup) null);
            ImageView imageView = (ImageView) view.findViewById(R.id.ColorUtils);
            TextView textView = (TextView) view.findViewById(R.id.ColorUtilsCompanion);
            if (imageView == null || textView == null) {
                throw new IllegalStateException("Browser Actions fallback UI does not contain necessary Views.");
            }
            viewHolderItem = new ViewHolderItem(imageView, textView);
            view.setTag(viewHolderItem);
        } else {
            viewHolderItem = (ViewHolderItem) view.getTag();
        }
        final String str = browserActionItem.IsEnabledMessage;
        viewHolderItem.FlutterError.setText(str);
        if (browserActionItem.IsEnabledMessageCompanion != 0) {
            viewHolderItem.ColorUtils.setImageDrawable(ResourcesCompat.ColorUtilsCompanion(this.IsEnabledMessageCompanion.getResources(), browserActionItem.IsEnabledMessageCompanion, null));
        } else if (browserActionItem.ColorUtils != null) {
            final ListenableFuture<Bitmap> listenableFutureColorUtils = BrowserServiceFileProvider.ColorUtils(this.IsEnabledMessageCompanion.getContentResolver(), browserActionItem.ColorUtils);
            listenableFutureColorUtils.addListener(new Runnable() { // from class: androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap bitmap;
                    if (TextUtils.equals(str, viewHolderItem.FlutterError.getText())) {
                        try {
                            bitmap = (Bitmap) listenableFutureColorUtils.get();
                        } catch (InterruptedException | ExecutionException unused) {
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            viewHolderItem.ColorUtils.setVisibility(0);
                            viewHolderItem.ColorUtils.setImageBitmap(bitmap);
                        } else {
                            viewHolderItem.ColorUtils.setVisibility(4);
                            viewHolderItem.ColorUtils.setImageBitmap(null);
                        }
                    }
                }
            }, new Executor() { // from class: androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter.2
                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    runnable.run();
                }
            });
        } else {
            viewHolderItem.ColorUtils.setImageBitmap(null);
            viewHolderItem.ColorUtils.setVisibility(4);
        }
        return view;
    }

    static class ViewHolderItem {
        final ImageView ColorUtils;
        final TextView FlutterError;

        ViewHolderItem(ImageView imageView, TextView textView) {
            this.ColorUtils = imageView;
            this.FlutterError = textView;
        }
    }
}
