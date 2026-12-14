// WebSocket通信を行うパッケージ
import 'package:stomp_dart_client/stomp_dart_client.dart';

// WebSocket通信を管理するクラス
class WebSocketService {

  // WebSocket接続を管理する変数
  StompClient? _client;

  // WebSocketサーバーに接続する
  void connect({
    required Function(String message) onMessageReceived,
  }) {
    _client = StompClient(
      config: StompConfig(
        url: 'ws://localhost:8080/ws',

        // 接続が成功したときの処理
        onConnect: (frame) {
          print('WebSocket接続成功');

          // メッセージの受信先を購読する
          _client!.subscribe(
            destination: '/topic/messages',
            callback: (frame) {
              if (frame.body != null) {
                onMessageReceived(frame.body!);
              }
            },
          );
        },

        // 接続エラー時の処理
        onWebSocketError: (error) {
          print('WebSocket接続エラー: $error');
        },
      ),
    );

    // 接続を開始する
    _client!.activate();
  }

  // メッセージを送信する
  void sendMessage(String message) {
    _client?.send(
      destination: '/app/chat',
      body: message,
    );
  }

  // WebSocket接続を切断する
  void disconnect() {
    _client?.deactivate();
  }
}