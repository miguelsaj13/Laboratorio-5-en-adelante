//Se utilizó ia para arreglar y lograr centrar ciertos componentes

package gt.uvg.feed.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FeedHeader(
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF242424)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "M",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            Text(
                text = "Lecturas",
                fontSize = 18.sp,
                modifier = Modifier.padding(start = 12.dp)
            )

            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Escribir",
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )

                Box(
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF98C9A3))
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Para ti",
                fontSize = 15.sp,
                color = if (selectedTab == "Para ti") Color.Black else Color.Gray,
                modifier = Modifier.clickable{
                    onTabSelected("Para ti")
                }
            )

            Text(
                text = "Siguiendo",
                fontSize = 15.sp,
                color = if (selectedTab == "Siguiendo") Color.Black else Color.Gray,
                modifier = Modifier.clickable{
                    onTabSelected("Siguiendo")
                }
            )

            Text(
                text = "Destacados",
                fontSize = 15.sp,
                color = if (selectedTab == "Destacados") Color.Black else Color.Gray,
                modifier = Modifier.clickable{
                    onTabSelected("Destacados")
                }
            )
        }

        HorizontalDivider(
            color = Color.LightGray,
            thickness = 1.dp
        )
    }
}