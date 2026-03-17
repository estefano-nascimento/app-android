package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;
import java.io.InputStream;
import okio.Okio;

/* JADX INFO: loaded from: classes5.dex */
class ContactsPhotoRequestHandler extends RequestHandler {
    private static final UriMatcher IsEnabledMessage;
    private final Context IsEnabledMessageCompanion;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        IsEnabledMessage = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    ContactsPhotoRequestHandler(Context context) {
        this.IsEnabledMessageCompanion = context;
    }

    @Override // com.squareup.picasso.RequestHandler
    public final boolean ColorUtilsCompanion(Request request) {
        Uri uri = request.ICustomTabsCallbackDefault;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && IsEnabledMessage.match(request.ICustomTabsCallbackDefault) != -1;
    }

    @Override // com.squareup.picasso.RequestHandler
    public final RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
        InputStream inputStreamOpenContactPhotoInputStream;
        ContentResolver contentResolver = this.IsEnabledMessageCompanion.getContentResolver();
        Uri uriLookupContact = request.ICustomTabsCallbackDefault;
        int iMatch = IsEnabledMessage.match(uriLookupContact);
        if (iMatch == 1) {
            uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uriLookupContact);
            inputStreamOpenContactPhotoInputStream = uriLookupContact == null ? null : ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
        } else {
            if (iMatch != 2) {
                if (iMatch != 3) {
                    if (iMatch != 4) {
                        StringBuilder sb = new StringBuilder("Invalid uri: ");
                        sb.append(uriLookupContact);
                        throw new IllegalStateException(sb.toString());
                    }
                }
            }
            inputStreamOpenContactPhotoInputStream = contentResolver.openInputStream(uriLookupContact);
        }
        if (inputStreamOpenContactPhotoInputStream == null) {
            return null;
        }
        return new RequestHandler.Result(Okio.FlutterError(inputStreamOpenContactPhotoInputStream), Picasso.LoadedFrom.DISK);
    }
}
