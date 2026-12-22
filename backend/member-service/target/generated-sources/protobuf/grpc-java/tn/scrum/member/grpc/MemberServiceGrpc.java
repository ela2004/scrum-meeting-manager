package tn.scrum.member.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: member.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MemberServiceGrpc {

  private MemberServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "member.MemberService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<tn.scrum.member.grpc.AuthRequest,
      tn.scrum.member.grpc.MemberReply> getAuthenticateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Authenticate",
      requestType = tn.scrum.member.grpc.AuthRequest.class,
      responseType = tn.scrum.member.grpc.MemberReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.scrum.member.grpc.AuthRequest,
      tn.scrum.member.grpc.MemberReply> getAuthenticateMethod() {
    io.grpc.MethodDescriptor<tn.scrum.member.grpc.AuthRequest, tn.scrum.member.grpc.MemberReply> getAuthenticateMethod;
    if ((getAuthenticateMethod = MemberServiceGrpc.getAuthenticateMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getAuthenticateMethod = MemberServiceGrpc.getAuthenticateMethod) == null) {
          MemberServiceGrpc.getAuthenticateMethod = getAuthenticateMethod =
              io.grpc.MethodDescriptor.<tn.scrum.member.grpc.AuthRequest, tn.scrum.member.grpc.MemberReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Authenticate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.scrum.member.grpc.AuthRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.scrum.member.grpc.MemberReply.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("Authenticate"))
              .build();
        }
      }
    }
    return getAuthenticateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.scrum.member.grpc.GetMemberRequest,
      tn.scrum.member.grpc.MemberReply> getGetMemberMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMember",
      requestType = tn.scrum.member.grpc.GetMemberRequest.class,
      responseType = tn.scrum.member.grpc.MemberReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.scrum.member.grpc.GetMemberRequest,
      tn.scrum.member.grpc.MemberReply> getGetMemberMethod() {
    io.grpc.MethodDescriptor<tn.scrum.member.grpc.GetMemberRequest, tn.scrum.member.grpc.MemberReply> getGetMemberMethod;
    if ((getGetMemberMethod = MemberServiceGrpc.getGetMemberMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getGetMemberMethod = MemberServiceGrpc.getGetMemberMethod) == null) {
          MemberServiceGrpc.getGetMemberMethod = getGetMemberMethod =
              io.grpc.MethodDescriptor.<tn.scrum.member.grpc.GetMemberRequest, tn.scrum.member.grpc.MemberReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMember"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.scrum.member.grpc.GetMemberRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.scrum.member.grpc.MemberReply.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("GetMember"))
              .build();
        }
      }
    }
    return getGetMemberMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.scrum.member.grpc.GetMembersRequest,
      tn.scrum.member.grpc.MembersReply> getGetMembersByIdsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMembersByIds",
      requestType = tn.scrum.member.grpc.GetMembersRequest.class,
      responseType = tn.scrum.member.grpc.MembersReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.scrum.member.grpc.GetMembersRequest,
      tn.scrum.member.grpc.MembersReply> getGetMembersByIdsMethod() {
    io.grpc.MethodDescriptor<tn.scrum.member.grpc.GetMembersRequest, tn.scrum.member.grpc.MembersReply> getGetMembersByIdsMethod;
    if ((getGetMembersByIdsMethod = MemberServiceGrpc.getGetMembersByIdsMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getGetMembersByIdsMethod = MemberServiceGrpc.getGetMembersByIdsMethod) == null) {
          MemberServiceGrpc.getGetMembersByIdsMethod = getGetMembersByIdsMethod =
              io.grpc.MethodDescriptor.<tn.scrum.member.grpc.GetMembersRequest, tn.scrum.member.grpc.MembersReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMembersByIds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.scrum.member.grpc.GetMembersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.scrum.member.grpc.MembersReply.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("GetMembersByIds"))
              .build();
        }
      }
    }
    return getGetMembersByIdsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.scrum.member.grpc.ListMembersRequest,
      tn.scrum.member.grpc.MembersReply> getListMembersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMembers",
      requestType = tn.scrum.member.grpc.ListMembersRequest.class,
      responseType = tn.scrum.member.grpc.MembersReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.scrum.member.grpc.ListMembersRequest,
      tn.scrum.member.grpc.MembersReply> getListMembersMethod() {
    io.grpc.MethodDescriptor<tn.scrum.member.grpc.ListMembersRequest, tn.scrum.member.grpc.MembersReply> getListMembersMethod;
    if ((getListMembersMethod = MemberServiceGrpc.getListMembersMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getListMembersMethod = MemberServiceGrpc.getListMembersMethod) == null) {
          MemberServiceGrpc.getListMembersMethod = getListMembersMethod =
              io.grpc.MethodDescriptor.<tn.scrum.member.grpc.ListMembersRequest, tn.scrum.member.grpc.MembersReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMembers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.scrum.member.grpc.ListMembersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.scrum.member.grpc.MembersReply.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("ListMembers"))
              .build();
        }
      }
    }
    return getListMembersMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MemberServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MemberServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MemberServiceStub>() {
        @java.lang.Override
        public MemberServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MemberServiceStub(channel, callOptions);
        }
      };
    return MemberServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MemberServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MemberServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MemberServiceBlockingStub>() {
        @java.lang.Override
        public MemberServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MemberServiceBlockingStub(channel, callOptions);
        }
      };
    return MemberServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MemberServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MemberServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MemberServiceFutureStub>() {
        @java.lang.Override
        public MemberServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MemberServiceFutureStub(channel, callOptions);
        }
      };
    return MemberServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void authenticate(tn.scrum.member.grpc.AuthRequest request,
        io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MemberReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuthenticateMethod(), responseObserver);
    }

    /**
     */
    default void getMember(tn.scrum.member.grpc.GetMemberRequest request,
        io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MemberReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMemberMethod(), responseObserver);
    }

    /**
     */
    default void getMembersByIds(tn.scrum.member.grpc.GetMembersRequest request,
        io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MembersReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMembersByIdsMethod(), responseObserver);
    }

    /**
     */
    default void listMembers(tn.scrum.member.grpc.ListMembersRequest request,
        io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MembersReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMembersMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service MemberService.
   */
  public static abstract class MemberServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return MemberServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service MemberService.
   */
  public static final class MemberServiceStub
      extends io.grpc.stub.AbstractAsyncStub<MemberServiceStub> {
    private MemberServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MemberServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MemberServiceStub(channel, callOptions);
    }

    /**
     */
    public void authenticate(tn.scrum.member.grpc.AuthRequest request,
        io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MemberReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuthenticateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getMember(tn.scrum.member.grpc.GetMemberRequest request,
        io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MemberReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMemberMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getMembersByIds(tn.scrum.member.grpc.GetMembersRequest request,
        io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MembersReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMembersByIdsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listMembers(tn.scrum.member.grpc.ListMembersRequest request,
        io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MembersReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMembersMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service MemberService.
   */
  public static final class MemberServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<MemberServiceBlockingStub> {
    private MemberServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MemberServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MemberServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public tn.scrum.member.grpc.MemberReply authenticate(tn.scrum.member.grpc.AuthRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuthenticateMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.scrum.member.grpc.MemberReply getMember(tn.scrum.member.grpc.GetMemberRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMemberMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.scrum.member.grpc.MembersReply getMembersByIds(tn.scrum.member.grpc.GetMembersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMembersByIdsMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.scrum.member.grpc.MembersReply listMembers(tn.scrum.member.grpc.ListMembersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMembersMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service MemberService.
   */
  public static final class MemberServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<MemberServiceFutureStub> {
    private MemberServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MemberServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MemberServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.scrum.member.grpc.MemberReply> authenticate(
        tn.scrum.member.grpc.AuthRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuthenticateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.scrum.member.grpc.MemberReply> getMember(
        tn.scrum.member.grpc.GetMemberRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMemberMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.scrum.member.grpc.MembersReply> getMembersByIds(
        tn.scrum.member.grpc.GetMembersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMembersByIdsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.scrum.member.grpc.MembersReply> listMembers(
        tn.scrum.member.grpc.ListMembersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMembersMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_AUTHENTICATE = 0;
  private static final int METHODID_GET_MEMBER = 1;
  private static final int METHODID_GET_MEMBERS_BY_IDS = 2;
  private static final int METHODID_LIST_MEMBERS = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_AUTHENTICATE:
          serviceImpl.authenticate((tn.scrum.member.grpc.AuthRequest) request,
              (io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MemberReply>) responseObserver);
          break;
        case METHODID_GET_MEMBER:
          serviceImpl.getMember((tn.scrum.member.grpc.GetMemberRequest) request,
              (io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MemberReply>) responseObserver);
          break;
        case METHODID_GET_MEMBERS_BY_IDS:
          serviceImpl.getMembersByIds((tn.scrum.member.grpc.GetMembersRequest) request,
              (io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MembersReply>) responseObserver);
          break;
        case METHODID_LIST_MEMBERS:
          serviceImpl.listMembers((tn.scrum.member.grpc.ListMembersRequest) request,
              (io.grpc.stub.StreamObserver<tn.scrum.member.grpc.MembersReply>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getAuthenticateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.scrum.member.grpc.AuthRequest,
              tn.scrum.member.grpc.MemberReply>(
                service, METHODID_AUTHENTICATE)))
        .addMethod(
          getGetMemberMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.scrum.member.grpc.GetMemberRequest,
              tn.scrum.member.grpc.MemberReply>(
                service, METHODID_GET_MEMBER)))
        .addMethod(
          getGetMembersByIdsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.scrum.member.grpc.GetMembersRequest,
              tn.scrum.member.grpc.MembersReply>(
                service, METHODID_GET_MEMBERS_BY_IDS)))
        .addMethod(
          getListMembersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.scrum.member.grpc.ListMembersRequest,
              tn.scrum.member.grpc.MembersReply>(
                service, METHODID_LIST_MEMBERS)))
        .build();
  }

  private static abstract class MemberServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MemberServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return tn.scrum.member.grpc.Member.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MemberService");
    }
  }

  private static final class MemberServiceFileDescriptorSupplier
      extends MemberServiceBaseDescriptorSupplier {
    MemberServiceFileDescriptorSupplier() {}
  }

  private static final class MemberServiceMethodDescriptorSupplier
      extends MemberServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    MemberServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (MemberServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MemberServiceFileDescriptorSupplier())
              .addMethod(getAuthenticateMethod())
              .addMethod(getGetMemberMethod())
              .addMethod(getGetMembersByIdsMethod())
              .addMethod(getListMembersMethod())
              .build();
        }
      }
    }
    return result;
  }
}
