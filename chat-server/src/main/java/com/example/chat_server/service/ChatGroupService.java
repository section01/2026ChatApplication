package com.example.chat_server.service;

import com.example.chat_server.entity.ChatGroup;
import com.example.chat_server.repository.ChatGroupRepository;
import com.example.chat_server.entity.User;
import com.example.chat_server.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// グループ情報を管理するService
@Service
public class ChatGroupService {

    private final ChatGroupRepository chatGroupRepository;

    // ユーザー情報を操作するRepository
    private final UserRepository userRepository;

    public ChatGroupService(
            ChatGroupRepository chatGroupRepository,
            UserRepository userRepository) {

        this.chatGroupRepository = chatGroupRepository;
        this.userRepository = userRepository;
    }

    // すべてのグループ情報を取得
    public List<ChatGroup> getGroups() {
        return chatGroupRepository.findAll();
    }

    // グループ情報を登録
    public ChatGroup saveGroup(ChatGroup chatGroup) {
        return chatGroupRepository.save(chatGroup);
    }

    // グループ名を変更
    public ChatGroup updateGroup(Long groupId, String newName) {

        // 指定されたグループIDからグループ情報を取得
        ChatGroup chatGroup = chatGroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("グループが見つかりません"));

        // グループ名を変更
        chatGroup.setName(newName);

        // 変更したグループ情報を保存
        return chatGroupRepository.save(chatGroup);
    }

    // グループを削除
    public void deleteGroup(Long groupId) {

        // 指定されたグループIDの存在を確認
        ChatGroup chatGroup = chatGroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("グループが見つかりません"));

        // グループ情報を削除
        chatGroupRepository.delete(chatGroup);
    }

    // グループにユーザーを追加
    public ChatGroup addUserToGroup(Long groupId, Long userId) {

        // 指定されたグループを取得
        ChatGroup chatGroup = chatGroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("グループが見つかりません"));

        // 指定されたユーザーを取得
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("ユーザーが見つかりません"));

        // グループにユーザーを追加
        chatGroup.getUsers().add(user);

        // 変更したグループ情報を保存
        return chatGroupRepository.save(chatGroup);
    }

    // グループからユーザーを削除
    public ChatGroup removeUserFromGroup(Long groupId, Long userId) {

        // 指定されたグループを取得
        ChatGroup chatGroup = chatGroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("グループが見つかりません"));

        // 指定されたユーザーを取得
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("ユーザーが見つかりません"));

        // グループのユーザー一覧から削除
        chatGroup.getUsers().remove(user);

        // 変更したグループ情報を保存
        return chatGroupRepository.save(chatGroup);
    }
}