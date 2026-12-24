# 双色球 AI 选号助手 Android 项目 V1.1

## V1.1增强
- 近30/60/100期可切换分析窗口。
- 红球/蓝球频次、冷热号、当前遗漏统计。
- 多维走势诊断：和值均值与波动、奇偶结构、三区分布、连号、跨度、与前一期重号、蓝球频次。
- 四种选号策略：均衡综合、偏热号、偏冷号、冷热混合。
- 组合筛选增加和值、奇偶、三区、跨度、连号结构评分，并尽量降低多组号码之间的重复。
- 自动保存预测记录，开奖期号匹配后自动对奖。

## 手机取得 APK
项目包含 GitHub Actions 云端构建配置 `.github/workflows/build-apk.yml`。
1. 手机上登录 GitHub，创建仓库。
2. 解压 ZIP，把所有文件（包括隐藏的 `.github` 文件夹）上传到仓库根目录。
3. 打开仓库 Actions，运行 Build Android APK。
4. 成功后下载 Artifact `ShuangseqiuAI-debug-apk`，解压得到 APK。
5. 手机点击 APK 安装，并按系统提示允许该来源安装应用。

本次交付仍是 Android Studio 项目 ZIP，不是已编译 APK；debug APK 适合个人测试。

## 数据源与限制
APP尝试使用中国福利彩票历史开奖接口：
`https://www.cwl.gov.cn/cwl_admin/front/cwlkj/search/kjxx/findDrawNotice?name=ssq&issueCount=100`
该接口可能调整、限流或不可用，失败时使用本机缓存。

## 重要说明
所谓“AI分析”在此版本中是可解释的统计评分与组合筛选，不是机器学习预测模型。彩票开奖结果随机，冷热、遗漏、和值等历史特征不能可靠预测下一期，也不会改变单注理论中奖概率。历史命中统计不代表未来中奖率，请理性娱乐。
