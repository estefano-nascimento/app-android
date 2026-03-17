package com.google.firestore.v1;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.Empty;
import io.grpc.BindableService;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientCall;
import io.grpc.MethodDescriptor;
import io.grpc.ServerCallHandler;
import io.grpc.ServerMethodDefinition;
import io.grpc.ServerServiceDefinition;
import io.grpc.ServiceDescriptor;
import io.grpc.protobuf.lite.ProtoLiteUtils;
import io.grpc.stub.AbstractAsyncStub;
import io.grpc.stub.AbstractBlockingStub;
import io.grpc.stub.AbstractFutureStub;
import io.grpc.stub.AbstractStub;
import io.grpc.stub.ClientCalls;
import io.grpc.stub.ServerCalls;
import io.grpc.stub.StreamObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class FirestoreGrpc {
    private static final int METHODID_BATCH_GET_DOCUMENTS = 5;
    private static final int METHODID_BEGIN_TRANSACTION = 6;
    private static final int METHODID_COMMIT = 7;
    private static final int METHODID_CREATE_DOCUMENT = 2;
    private static final int METHODID_DELETE_DOCUMENT = 4;
    private static final int METHODID_GET_DOCUMENT = 0;
    private static final int METHODID_LISTEN = 13;
    private static final int METHODID_LIST_COLLECTION_IDS = 11;
    private static final int METHODID_LIST_DOCUMENTS = 1;
    private static final int METHODID_ROLLBACK = 8;
    private static final int METHODID_RUN_AGGREGATION_QUERY = 10;
    private static final int METHODID_RUN_QUERY = 9;
    private static final int METHODID_UPDATE_DOCUMENT = 3;
    private static final int METHODID_WRITE = 12;
    public static final String SERVICE_NAME = "google.firestore.v1.Firestore";
    private static volatile MethodDescriptor<BatchGetDocumentsRequest, BatchGetDocumentsResponse> getBatchGetDocumentsMethod;
    private static volatile MethodDescriptor<BeginTransactionRequest, BeginTransactionResponse> getBeginTransactionMethod;
    private static volatile MethodDescriptor<CommitRequest, CommitResponse> getCommitMethod;
    private static volatile MethodDescriptor<CreateDocumentRequest, Document> getCreateDocumentMethod;
    private static volatile MethodDescriptor<DeleteDocumentRequest, Empty> getDeleteDocumentMethod;
    private static volatile MethodDescriptor<GetDocumentRequest, Document> getGetDocumentMethod;
    private static volatile MethodDescriptor<ListCollectionIdsRequest, ListCollectionIdsResponse> getListCollectionIdsMethod;
    private static volatile MethodDescriptor<ListDocumentsRequest, ListDocumentsResponse> getListDocumentsMethod;
    private static volatile MethodDescriptor<ListenRequest, ListenResponse> getListenMethod;
    private static volatile MethodDescriptor<RollbackRequest, Empty> getRollbackMethod;
    private static volatile MethodDescriptor<RunAggregationQueryRequest, RunAggregationQueryResponse> getRunAggregationQueryMethod;
    private static volatile MethodDescriptor<RunQueryRequest, RunQueryResponse> getRunQueryMethod;
    private static volatile MethodDescriptor<UpdateDocumentRequest, Document> getUpdateDocumentMethod;
    private static volatile MethodDescriptor<WriteRequest, WriteResponse> getWriteMethod;
    private static volatile ServiceDescriptor serviceDescriptor;

    private FirestoreGrpc() {
    }

    public static MethodDescriptor<GetDocumentRequest, Document> getGetDocumentMethod() {
        MethodDescriptor<GetDocumentRequest, Document> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<GetDocumentRequest, Document> methodDescriptor = getGetDocumentMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getGetDocumentMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "GetDocument");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(GetDocumentRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(Document.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getGetDocumentMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<ListDocumentsRequest, ListDocumentsResponse> getListDocumentsMethod() {
        MethodDescriptor<ListDocumentsRequest, ListDocumentsResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<ListDocumentsRequest, ListDocumentsResponse> methodDescriptor = getListDocumentsMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getListDocumentsMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "ListDocuments");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(ListDocumentsRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(ListDocumentsResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getListDocumentsMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<CreateDocumentRequest, Document> getCreateDocumentMethod() {
        MethodDescriptor<CreateDocumentRequest, Document> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<CreateDocumentRequest, Document> methodDescriptor = getCreateDocumentMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getCreateDocumentMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "CreateDocument");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(CreateDocumentRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(Document.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getCreateDocumentMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<UpdateDocumentRequest, Document> getUpdateDocumentMethod() {
        MethodDescriptor<UpdateDocumentRequest, Document> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<UpdateDocumentRequest, Document> methodDescriptor = getUpdateDocumentMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getUpdateDocumentMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "UpdateDocument");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(UpdateDocumentRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(Document.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getUpdateDocumentMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<DeleteDocumentRequest, Empty> getDeleteDocumentMethod() {
        MethodDescriptor<DeleteDocumentRequest, Empty> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<DeleteDocumentRequest, Empty> methodDescriptor = getDeleteDocumentMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getDeleteDocumentMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "DeleteDocument");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(DeleteDocumentRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(Empty.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getDeleteDocumentMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<BatchGetDocumentsRequest, BatchGetDocumentsResponse> getBatchGetDocumentsMethod() {
        MethodDescriptor<BatchGetDocumentsRequest, BatchGetDocumentsResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<BatchGetDocumentsRequest, BatchGetDocumentsResponse> methodDescriptor = getBatchGetDocumentsMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getBatchGetDocumentsMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.SERVER_STREAMING;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "BatchGetDocuments");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(BatchGetDocumentsRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(BatchGetDocumentsResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getBatchGetDocumentsMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<BeginTransactionRequest, BeginTransactionResponse> getBeginTransactionMethod() {
        MethodDescriptor<BeginTransactionRequest, BeginTransactionResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<BeginTransactionRequest, BeginTransactionResponse> methodDescriptor = getBeginTransactionMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getBeginTransactionMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "BeginTransaction");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(BeginTransactionRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(BeginTransactionResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getBeginTransactionMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<CommitRequest, CommitResponse> getCommitMethod() {
        MethodDescriptor<CommitRequest, CommitResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<CommitRequest, CommitResponse> methodDescriptor = getCommitMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getCommitMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "Commit");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(CommitRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(CommitResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getCommitMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<RollbackRequest, Empty> getRollbackMethod() {
        MethodDescriptor<RollbackRequest, Empty> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<RollbackRequest, Empty> methodDescriptor = getRollbackMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getRollbackMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "Rollback");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(RollbackRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(Empty.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getRollbackMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<RunQueryRequest, RunQueryResponse> getRunQueryMethod() {
        MethodDescriptor<RunQueryRequest, RunQueryResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<RunQueryRequest, RunQueryResponse> methodDescriptor = getRunQueryMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getRunQueryMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.SERVER_STREAMING;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "RunQuery");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(RunQueryRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(RunQueryResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getRunQueryMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<RunAggregationQueryRequest, RunAggregationQueryResponse> getRunAggregationQueryMethod() {
        MethodDescriptor<RunAggregationQueryRequest, RunAggregationQueryResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<RunAggregationQueryRequest, RunAggregationQueryResponse> methodDescriptor = getRunAggregationQueryMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getRunAggregationQueryMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.SERVER_STREAMING;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "RunAggregationQuery");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(RunAggregationQueryRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(RunAggregationQueryResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getRunAggregationQueryMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<WriteRequest, WriteResponse> getWriteMethod() {
        MethodDescriptor<WriteRequest, WriteResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<WriteRequest, WriteResponse> methodDescriptor = getWriteMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getWriteMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.BIDI_STREAMING;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "Write");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(WriteRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(WriteResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getWriteMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<ListenRequest, ListenResponse> getListenMethod() {
        MethodDescriptor<ListenRequest, ListenResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<ListenRequest, ListenResponse> methodDescriptor = getListenMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getListenMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.BIDI_STREAMING;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "Listen");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(ListenRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(ListenResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getListenMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static MethodDescriptor<ListCollectionIdsRequest, ListCollectionIdsResponse> getListCollectionIdsMethod() {
        MethodDescriptor<ListCollectionIdsRequest, ListCollectionIdsResponse> methodDescriptorIsEnabledMessageCompanion;
        MethodDescriptor<ListCollectionIdsRequest, ListCollectionIdsResponse> methodDescriptor = getListCollectionIdsMethod;
        if (methodDescriptor != null) {
            return methodDescriptor;
        }
        synchronized (FirestoreGrpc.class) {
            methodDescriptorIsEnabledMessageCompanion = getListCollectionIdsMethod;
            if (methodDescriptorIsEnabledMessageCompanion == null) {
                MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
                builderIsEnabledMessage.ToggleMessageCompanion = MethodDescriptor.MethodType.UNARY;
                builderIsEnabledMessage.IsEnabledMessageCompanion = MethodDescriptor.IsEnabledMessageCompanion(SERVICE_NAME, "ListCollectionIds");
                builderIsEnabledMessage.Messages_gKt = true;
                builderIsEnabledMessage.IsEnabledMessage = ProtoLiteUtils.IsEnabledMessage(ListCollectionIdsRequest.getDefaultInstance());
                builderIsEnabledMessage.FlutterError = ProtoLiteUtils.IsEnabledMessage(ListCollectionIdsResponse.getDefaultInstance());
                methodDescriptorIsEnabledMessageCompanion = builderIsEnabledMessage.IsEnabledMessageCompanion();
                getListCollectionIdsMethod = methodDescriptorIsEnabledMessageCompanion;
            }
        }
        return methodDescriptorIsEnabledMessageCompanion;
    }

    public static FirestoreStub newStub(Channel channel) {
        return (FirestoreStub) FirestoreStub.newStub(new AbstractStub.StubFactory<FirestoreStub>() { // from class: com.google.firestore.v1.FirestoreGrpc.1
            @Override // io.grpc.stub.AbstractStub.StubFactory
            public FirestoreStub newStub(Channel channel2, CallOptions callOptions) {
                return new FirestoreStub(channel2, callOptions);
            }
        }, channel);
    }

    public static FirestoreBlockingStub newBlockingStub(Channel channel) {
        return (FirestoreBlockingStub) FirestoreBlockingStub.newStub(new AbstractStub.StubFactory<FirestoreBlockingStub>() { // from class: com.google.firestore.v1.FirestoreGrpc.2
            @Override // io.grpc.stub.AbstractStub.StubFactory
            public FirestoreBlockingStub newStub(Channel channel2, CallOptions callOptions) {
                return new FirestoreBlockingStub(channel2, callOptions);
            }
        }, channel);
    }

    public static FirestoreFutureStub newFutureStub(Channel channel) {
        return (FirestoreFutureStub) FirestoreFutureStub.newStub(new AbstractStub.StubFactory<FirestoreFutureStub>() { // from class: com.google.firestore.v1.FirestoreGrpc.3
            @Override // io.grpc.stub.AbstractStub.StubFactory
            public FirestoreFutureStub newStub(Channel channel2, CallOptions callOptions) {
                return new FirestoreFutureStub(channel2, callOptions);
            }
        }, channel);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static abstract class FirestoreImplBase implements BindableService {
        public void getDocument(GetDocumentRequest getDocumentRequest, StreamObserver<Document> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getGetDocumentMethod(), streamObserver);
        }

        public void listDocuments(ListDocumentsRequest listDocumentsRequest, StreamObserver<ListDocumentsResponse> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getListDocumentsMethod(), streamObserver);
        }

        public void createDocument(CreateDocumentRequest createDocumentRequest, StreamObserver<Document> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getCreateDocumentMethod(), streamObserver);
        }

        public void updateDocument(UpdateDocumentRequest updateDocumentRequest, StreamObserver<Document> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getUpdateDocumentMethod(), streamObserver);
        }

        public void deleteDocument(DeleteDocumentRequest deleteDocumentRequest, StreamObserver<Empty> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getDeleteDocumentMethod(), streamObserver);
        }

        public void batchGetDocuments(BatchGetDocumentsRequest batchGetDocumentsRequest, StreamObserver<BatchGetDocumentsResponse> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getBatchGetDocumentsMethod(), streamObserver);
        }

        public void beginTransaction(BeginTransactionRequest beginTransactionRequest, StreamObserver<BeginTransactionResponse> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getBeginTransactionMethod(), streamObserver);
        }

        public void commit(CommitRequest commitRequest, StreamObserver<CommitResponse> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getCommitMethod(), streamObserver);
        }

        public void rollback(RollbackRequest rollbackRequest, StreamObserver<Empty> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getRollbackMethod(), streamObserver);
        }

        public void runQuery(RunQueryRequest runQueryRequest, StreamObserver<RunQueryResponse> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getRunQueryMethod(), streamObserver);
        }

        public void runAggregationQuery(RunAggregationQueryRequest runAggregationQueryRequest, StreamObserver<RunAggregationQueryResponse> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getRunAggregationQueryMethod(), streamObserver);
        }

        public StreamObserver<WriteRequest> write(StreamObserver<WriteResponse> streamObserver) {
            return ServerCalls.ColorUtilsCompanion(FirestoreGrpc.getWriteMethod(), streamObserver);
        }

        public StreamObserver<ListenRequest> listen(StreamObserver<ListenResponse> streamObserver) {
            return ServerCalls.ColorUtilsCompanion(FirestoreGrpc.getListenMethod(), streamObserver);
        }

        public void listCollectionIds(ListCollectionIdsRequest listCollectionIdsRequest, StreamObserver<ListCollectionIdsResponse> streamObserver) {
            ServerCalls.ColorUtils(FirestoreGrpc.getListCollectionIdsMethod(), streamObserver);
        }

        public final ServerServiceDefinition bindService() {
            ServerServiceDefinition.Builder builderColorUtilsCompanion = ServerServiceDefinition.IsEnabledMessageCompanion(FirestoreGrpc.getServiceDescriptor()).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getGetDocumentMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 0)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getListDocumentsMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 1)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getCreateDocumentMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 2)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getUpdateDocumentMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 3)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getDeleteDocumentMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 4)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getBatchGetDocumentsMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.ColorUtils(new MethodHandlers(this, 5)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getBeginTransactionMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 6)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getCommitMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 7)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getRollbackMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 8)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getRunQueryMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.ColorUtils(new MethodHandlers(this, 9)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getRunAggregationQueryMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.ColorUtils(new MethodHandlers(this, 10)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getWriteMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.ColorUtilsCompanion(new MethodHandlers(this, 12)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getListenMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.ColorUtilsCompanion(new MethodHandlers(this, 13)), "handler must not be null"))).ColorUtilsCompanion(ServerMethodDefinition.ColorUtilsCompanion((MethodDescriptor) Preconditions.checkNotNull(FirestoreGrpc.getListCollectionIdsMethod(), "method must not be null"), (ServerCallHandler) Preconditions.checkNotNull(ServerCalls.IsEnabledMessageCompanion(new MethodHandlers(this, 11)), "handler must not be null")));
            ServiceDescriptor serviceDescriptor = builderColorUtilsCompanion.FlutterError;
            if (serviceDescriptor == null) {
                ArrayList arrayList = new ArrayList(builderColorUtilsCompanion.ColorUtilsCompanion.size());
                Iterator<ServerMethodDefinition<?, ?>> it = builderColorUtilsCompanion.ColorUtilsCompanion.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().ColorUtilsCompanion);
                }
                serviceDescriptor = new ServiceDescriptor(builderColorUtilsCompanion.IsEnabledMessage, arrayList);
            }
            HashMap map = new HashMap(builderColorUtilsCompanion.ColorUtilsCompanion);
            for (MethodDescriptor<?, ?> methodDescriptor : serviceDescriptor.ColorUtilsCompanion) {
                ServerMethodDefinition serverMethodDefinition = (ServerMethodDefinition) map.remove(methodDescriptor.ColorUtils);
                if (serverMethodDefinition == null) {
                    StringBuilder sb = new StringBuilder("No method bound for descriptor entry ");
                    sb.append(methodDescriptor.ColorUtils);
                    throw new IllegalStateException(sb.toString());
                }
                if (serverMethodDefinition.ColorUtilsCompanion != methodDescriptor) {
                    StringBuilder sb2 = new StringBuilder("Bound method for ");
                    sb2.append(methodDescriptor.ColorUtils);
                    sb2.append(" not same instance as method in service descriptor");
                    throw new IllegalStateException(sb2.toString());
                }
            }
            if (map.size() > 0) {
                StringBuilder sb3 = new StringBuilder("No entry in descriptor matching bound method ");
                sb3.append(((ServerMethodDefinition) map.values().iterator().next()).ColorUtilsCompanion.ColorUtils);
                throw new IllegalStateException(sb3.toString());
            }
            return new ServerServiceDefinition(serviceDescriptor, builderColorUtilsCompanion.ColorUtilsCompanion, (byte) 0);
        }
    }

    public static final class FirestoreStub extends AbstractAsyncStub<FirestoreStub> {
        private FirestoreStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public final FirestoreStub build(Channel channel, CallOptions callOptions) {
            return new FirestoreStub(channel, callOptions);
        }

        public final void getDocument(GetDocumentRequest getDocumentRequest, StreamObserver<Document> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getGetDocumentMethod(), getCallOptions()), getDocumentRequest, streamObserver);
        }

        public final void listDocuments(ListDocumentsRequest listDocumentsRequest, StreamObserver<ListDocumentsResponse> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getListDocumentsMethod(), getCallOptions()), listDocumentsRequest, streamObserver);
        }

        public final void createDocument(CreateDocumentRequest createDocumentRequest, StreamObserver<Document> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getCreateDocumentMethod(), getCallOptions()), createDocumentRequest, streamObserver);
        }

        public final void updateDocument(UpdateDocumentRequest updateDocumentRequest, StreamObserver<Document> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getUpdateDocumentMethod(), getCallOptions()), updateDocumentRequest, streamObserver);
        }

        public final void deleteDocument(DeleteDocumentRequest deleteDocumentRequest, StreamObserver<Empty> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getDeleteDocumentMethod(), getCallOptions()), deleteDocumentRequest, streamObserver);
        }

        public final void batchGetDocuments(BatchGetDocumentsRequest batchGetDocumentsRequest, StreamObserver<BatchGetDocumentsResponse> streamObserver) {
            ClientCalls.IsEnabledMessage(getChannel().ColorUtils(FirestoreGrpc.getBatchGetDocumentsMethod(), getCallOptions()), batchGetDocumentsRequest, streamObserver);
        }

        public final void beginTransaction(BeginTransactionRequest beginTransactionRequest, StreamObserver<BeginTransactionResponse> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getBeginTransactionMethod(), getCallOptions()), beginTransactionRequest, streamObserver);
        }

        public final void commit(CommitRequest commitRequest, StreamObserver<CommitResponse> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getCommitMethod(), getCallOptions()), commitRequest, streamObserver);
        }

        public final void rollback(RollbackRequest rollbackRequest, StreamObserver<Empty> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getRollbackMethod(), getCallOptions()), rollbackRequest, streamObserver);
        }

        public final void runQuery(RunQueryRequest runQueryRequest, StreamObserver<RunQueryResponse> streamObserver) {
            ClientCalls.IsEnabledMessage(getChannel().ColorUtils(FirestoreGrpc.getRunQueryMethod(), getCallOptions()), runQueryRequest, streamObserver);
        }

        public final void runAggregationQuery(RunAggregationQueryRequest runAggregationQueryRequest, StreamObserver<RunAggregationQueryResponse> streamObserver) {
            ClientCalls.IsEnabledMessage(getChannel().ColorUtils(FirestoreGrpc.getRunAggregationQueryMethod(), getCallOptions()), runAggregationQueryRequest, streamObserver);
        }

        public final StreamObserver<WriteRequest> write(StreamObserver<WriteResponse> streamObserver) {
            return ClientCalls.FlutterError(getChannel().ColorUtils(FirestoreGrpc.getWriteMethod(), getCallOptions()), (StreamObserver) streamObserver);
        }

        public final StreamObserver<ListenRequest> listen(StreamObserver<ListenResponse> streamObserver) {
            return ClientCalls.FlutterError(getChannel().ColorUtils(FirestoreGrpc.getListenMethod(), getCallOptions()), (StreamObserver) streamObserver);
        }

        public final void listCollectionIds(ListCollectionIdsRequest listCollectionIdsRequest, StreamObserver<ListCollectionIdsResponse> streamObserver) {
            ClientCalls.IsEnabledMessageCompanion(getChannel().ColorUtils(FirestoreGrpc.getListCollectionIdsMethod(), getCallOptions()), listCollectionIdsRequest, streamObserver);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class FirestoreBlockingStub extends AbstractBlockingStub<FirestoreBlockingStub> {
        private FirestoreBlockingStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public final FirestoreBlockingStub build(Channel channel, CallOptions callOptions) {
            return new FirestoreBlockingStub(channel, callOptions);
        }

        public final Document getDocument(GetDocumentRequest getDocumentRequest) {
            return (Document) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getGetDocumentMethod(), getCallOptions(), getDocumentRequest);
        }

        public final ListDocumentsResponse listDocuments(ListDocumentsRequest listDocumentsRequest) {
            return (ListDocumentsResponse) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getListDocumentsMethod(), getCallOptions(), listDocumentsRequest);
        }

        public final Document createDocument(CreateDocumentRequest createDocumentRequest) {
            return (Document) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getCreateDocumentMethod(), getCallOptions(), createDocumentRequest);
        }

        public final Document updateDocument(UpdateDocumentRequest updateDocumentRequest) {
            return (Document) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getUpdateDocumentMethod(), getCallOptions(), updateDocumentRequest);
        }

        public final Empty deleteDocument(DeleteDocumentRequest deleteDocumentRequest) {
            return (Empty) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getDeleteDocumentMethod(), getCallOptions(), deleteDocumentRequest);
        }

        public final Iterator<BatchGetDocumentsResponse> batchGetDocuments(BatchGetDocumentsRequest batchGetDocumentsRequest) {
            return ClientCalls.IsEnabledMessageCompanion(getChannel(), FirestoreGrpc.getBatchGetDocumentsMethod(), getCallOptions(), batchGetDocumentsRequest);
        }

        public final BeginTransactionResponse beginTransaction(BeginTransactionRequest beginTransactionRequest) {
            return (BeginTransactionResponse) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getBeginTransactionMethod(), getCallOptions(), beginTransactionRequest);
        }

        public final CommitResponse commit(CommitRequest commitRequest) {
            return (CommitResponse) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getCommitMethod(), getCallOptions(), commitRequest);
        }

        public final Empty rollback(RollbackRequest rollbackRequest) {
            return (Empty) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getRollbackMethod(), getCallOptions(), rollbackRequest);
        }

        public final Iterator<RunQueryResponse> runQuery(RunQueryRequest runQueryRequest) {
            return ClientCalls.IsEnabledMessageCompanion(getChannel(), FirestoreGrpc.getRunQueryMethod(), getCallOptions(), runQueryRequest);
        }

        public final Iterator<RunAggregationQueryResponse> runAggregationQuery(RunAggregationQueryRequest runAggregationQueryRequest) {
            return ClientCalls.IsEnabledMessageCompanion(getChannel(), FirestoreGrpc.getRunAggregationQueryMethod(), getCallOptions(), runAggregationQueryRequest);
        }

        public final ListCollectionIdsResponse listCollectionIds(ListCollectionIdsRequest listCollectionIdsRequest) {
            return (ListCollectionIdsResponse) ClientCalls.IsEnabledMessage(getChannel(), FirestoreGrpc.getListCollectionIdsMethod(), getCallOptions(), listCollectionIdsRequest);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class FirestoreFutureStub extends AbstractFutureStub<FirestoreFutureStub> {
        private FirestoreFutureStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public final FirestoreFutureStub build(Channel channel, CallOptions callOptions) {
            return new FirestoreFutureStub(channel, callOptions);
        }

        public final ListenableFuture<Document> getDocument(GetDocumentRequest getDocumentRequest) {
            return ClientCalls.FlutterError((ClientCall<GetDocumentRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getGetDocumentMethod(), getCallOptions()), getDocumentRequest);
        }

        public final ListenableFuture<ListDocumentsResponse> listDocuments(ListDocumentsRequest listDocumentsRequest) {
            return ClientCalls.FlutterError((ClientCall<ListDocumentsRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getListDocumentsMethod(), getCallOptions()), listDocumentsRequest);
        }

        public final ListenableFuture<Document> createDocument(CreateDocumentRequest createDocumentRequest) {
            return ClientCalls.FlutterError((ClientCall<CreateDocumentRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getCreateDocumentMethod(), getCallOptions()), createDocumentRequest);
        }

        public final ListenableFuture<Document> updateDocument(UpdateDocumentRequest updateDocumentRequest) {
            return ClientCalls.FlutterError((ClientCall<UpdateDocumentRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getUpdateDocumentMethod(), getCallOptions()), updateDocumentRequest);
        }

        public final ListenableFuture<Empty> deleteDocument(DeleteDocumentRequest deleteDocumentRequest) {
            return ClientCalls.FlutterError((ClientCall<DeleteDocumentRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getDeleteDocumentMethod(), getCallOptions()), deleteDocumentRequest);
        }

        public final ListenableFuture<BeginTransactionResponse> beginTransaction(BeginTransactionRequest beginTransactionRequest) {
            return ClientCalls.FlutterError((ClientCall<BeginTransactionRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getBeginTransactionMethod(), getCallOptions()), beginTransactionRequest);
        }

        public final ListenableFuture<CommitResponse> commit(CommitRequest commitRequest) {
            return ClientCalls.FlutterError((ClientCall<CommitRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getCommitMethod(), getCallOptions()), commitRequest);
        }

        public final ListenableFuture<Empty> rollback(RollbackRequest rollbackRequest) {
            return ClientCalls.FlutterError((ClientCall<RollbackRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getRollbackMethod(), getCallOptions()), rollbackRequest);
        }

        public final ListenableFuture<ListCollectionIdsResponse> listCollectionIds(ListCollectionIdsRequest listCollectionIdsRequest) {
            return ClientCalls.FlutterError((ClientCall<ListCollectionIdsRequest, RespT>) getChannel().ColorUtils(FirestoreGrpc.getListCollectionIdsMethod(), getCallOptions()), listCollectionIdsRequest);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class MethodHandlers<Req, Resp> implements ServerCalls.UnaryMethod<Req, Resp>, ServerCalls.ServerStreamingMethod<Req, Resp>, ServerCalls.ClientStreamingMethod<Req, Resp>, ServerCalls.BidiStreamingMethod<Req, Resp> {
        private final int methodId;
        private final FirestoreImplBase serviceImpl;

        MethodHandlers(FirestoreImplBase firestoreImplBase, int i) {
            this.serviceImpl = firestoreImplBase;
            this.methodId = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.stub.ServerCalls.UnaryRequestMethod
        public final void invoke(Req req, StreamObserver<Resp> streamObserver) {
            switch (this.methodId) {
                case 0:
                    this.serviceImpl.getDocument((GetDocumentRequest) req, streamObserver);
                    return;
                case 1:
                    this.serviceImpl.listDocuments((ListDocumentsRequest) req, streamObserver);
                    return;
                case 2:
                    this.serviceImpl.createDocument((CreateDocumentRequest) req, streamObserver);
                    return;
                case 3:
                    this.serviceImpl.updateDocument((UpdateDocumentRequest) req, streamObserver);
                    return;
                case 4:
                    this.serviceImpl.deleteDocument((DeleteDocumentRequest) req, streamObserver);
                    return;
                case 5:
                    this.serviceImpl.batchGetDocuments((BatchGetDocumentsRequest) req, streamObserver);
                    return;
                case 6:
                    this.serviceImpl.beginTransaction((BeginTransactionRequest) req, streamObserver);
                    return;
                case 7:
                    this.serviceImpl.commit((CommitRequest) req, streamObserver);
                    return;
                case 8:
                    this.serviceImpl.rollback((RollbackRequest) req, streamObserver);
                    return;
                case 9:
                    this.serviceImpl.runQuery((RunQueryRequest) req, streamObserver);
                    return;
                case 10:
                    this.serviceImpl.runAggregationQuery((RunAggregationQueryRequest) req, streamObserver);
                    return;
                case 11:
                    this.serviceImpl.listCollectionIds((ListCollectionIdsRequest) req, streamObserver);
                    return;
                default:
                    throw new AssertionError();
            }
        }

        @Override // io.grpc.stub.ServerCalls.StreamingRequestMethod
        public final StreamObserver<Req> invoke(StreamObserver<Resp> streamObserver) {
            int i = this.methodId;
            if (i == 12) {
                return (StreamObserver<Req>) this.serviceImpl.write(streamObserver);
            }
            if (i == 13) {
                return (StreamObserver<Req>) this.serviceImpl.listen(streamObserver);
            }
            throw new AssertionError();
        }
    }

    public static ServiceDescriptor getServiceDescriptor() {
        ServiceDescriptor serviceDescriptor2;
        ServiceDescriptor serviceDescriptor3 = serviceDescriptor;
        if (serviceDescriptor3 != null) {
            return serviceDescriptor3;
        }
        synchronized (FirestoreGrpc.class) {
            serviceDescriptor2 = serviceDescriptor;
            if (serviceDescriptor2 == null) {
                ServiceDescriptor.Builder builderColorUtils = ServiceDescriptor.ColorUtils(SERVICE_NAME);
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getGetDocumentMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getListDocumentsMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getCreateDocumentMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getUpdateDocumentMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getDeleteDocumentMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getBatchGetDocumentsMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getBeginTransactionMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getCommitMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getRollbackMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getRunQueryMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getRunAggregationQueryMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getWriteMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getListenMethod(), "method"));
                builderColorUtils.IsEnabledMessage.add((MethodDescriptor) Preconditions.checkNotNull(getListCollectionIdsMethod(), "method"));
                ServiceDescriptor serviceDescriptor4 = new ServiceDescriptor(builderColorUtils, (byte) 0);
                serviceDescriptor = serviceDescriptor4;
                serviceDescriptor2 = serviceDescriptor4;
            }
        }
        return serviceDescriptor2;
    }
}
