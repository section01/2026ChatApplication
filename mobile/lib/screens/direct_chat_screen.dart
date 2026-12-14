import 'package:flutter/material.dart';

import '../models/message.dart';
import '../widgets/message_list.dart';

class DirectChatScreen extends StatefulWidget {
  const DirectChatScreen({super.key}); 

  @override
  State<DirectChatScreen> createState() => _DirectChatScreenState();
}

class _DirectChatScreenState extends State<DirectChatScreen> {
  late List<Message> _messageList;
  final TextEditingController _textController = TextEditingController();
  final ScrollController _scrollController = ScrollController();

  @override
  void initState() {
    super.initState();
    _messageList = List.from(messages);
  }

  @override
  void dispose() {
    _textController.dispose();
    _scrollController.dispose();
    super.dispose();
  }

  void _sendMessage() {
    final text = _textController.text.trim();
    if (text.isEmpty) return;

    final newMessage = Message(
      senderName: "自分",
      text: text,
      createdAt: DateTime.now(),
      isMine: true,
    );

    setState(() {
      _messageList.add(newMessage);
    });

    // 入力欄をクリアする
    _textController.clear();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text("個人チャット"),
        centerTitle: true,
      ),
      body: Column(
        children: [
          // メッセージ一覧
          Expanded(
            child: MessageList(
              messages: _messageList,
              controller: _scrollController,
            ),
          ),

          // 入力欄
          Container(
            padding: const EdgeInsets.all(8),
            color: Colors.grey.shade200,
            child: Row(
              children: [
                Expanded(
                  child: TextField(
                    controller: _textController,
                    decoration: const InputDecoration(
                      hintText: "メッセージを入力",
                      border: OutlineInputBorder(),
                    ),
                    onSubmitted: (_) => _sendMessage(),
                  ),
                ),
                const SizedBox(width: 8),
                ElevatedButton(
                  onPressed: _sendMessage,
                  child: const Text("送信"),
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }
}