package com.example.petcommunity.ui.screens.community

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState  // 添加这行：用于从Flow收集状态
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel  // 添加这行：用于获取ViewModel
import coil.compose.rememberAsyncImagePainter
import com.example.petcommunity.ui.components.BottomNavigationBar
import com.example.petcommunity.ui.components.BottomNavItem
import com.example.petcommunity.ui.viewmodels.CommunityViewModel  // 添加这行：导入ViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunityScreen(
    onNavigateToShop: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onPostClick: (String) -> Unit = {}
) {
    // 获取ViewModel实例 - 这行是关键！
    val viewModel: CommunityViewModel = viewModel()

    // 从ViewModel的Flow中收集状态
    val posts by viewModel.posts.collectAsState()  // 使用ViewModel的数据
    val isLoading by viewModel.isLoading.collectAsState()

    // 底部导航栏选中的标签
    var selectedTab by remember { mutableStateOf("社区") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "宠物社区",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = { /* 发布动态 */ }) {
                        Icon(Icons.Default.Add, contentDescription = "发布")
                    }
                }
            )
        },
        bottomBar = {
            BottomNavigationBar(
                items = listOf(
                    BottomNavItem("社区", "community", Icons.Default.FavoriteBorder),
                    BottomNavItem("商城", "shop", Icons.Default.FavoriteBorder),
                    BottomNavItem("我的", "profile", Icons.Default.FavoriteBorder)
                ),
                currentRoute = selectedTab,
                onItemClick = { item ->
                    selectedTab = item.name
                    when(item.name) {
                        "商城" -> onNavigateToShop()
                        "我的" -> onNavigateToProfile()
                    }
                }
            )
        }
    ) { paddingValues ->
        // 加载状态
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            // 显示动态列表
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                items(posts) { post ->
                    PostCard(
                        post = post,
                        onLikeClick = { postId ->
                            // 调用ViewModel的点赞方法
                            viewModel.likePost(postId)
                        },
                        onCommentClick = { postId ->
                            // 处理评论
                            onPostClick(postId)
                        },
                        onShareClick = { postId ->
                            // 处理分享
                            println("Share post: $postId")
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun PostCard(
    post: com.example.petcommunity.domain.models.Post,  // 使用完整的包名路径
    onLikeClick: (String) -> Unit,
    onCommentClick: (String) -> Unit,
    onShareClick: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // 用户信息行
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = post.username.take(1),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = post.username,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = post.time,
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                IconButton(onClick = {}) {
                    Icon(Icons.Default.MoreVert, contentDescription = "更多")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 内容
            Text(
                text = post.content,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            // 图片展示
            if (post.images.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))

                val imageUrl = post.images.first()
                if (imageUrl.startsWith("http")) {
                    Image(
                        painter = rememberAsyncImagePainter(model = imageUrl),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 互动按钮行
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { onLikeClick(post.id) },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = if (post.liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "点赞",
                            tint = if (post.liked) Color.Red else Color.Gray
                        )
                    }
                    Text(
                        text = "${post.likes}",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { onCommentClick(post.id) },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(Icons.Default.Send, contentDescription = "评论")
                    }
                    Text(
                        text = "${post.comments}",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }
    }
}

// 注意：这里移除了本地的Post数据类定义，因为我们现在使用domain/models/Post.kt中的定义
// 确保domain/models/Post.kt文件存在