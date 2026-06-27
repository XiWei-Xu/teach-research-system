// 把数据库里的 Image 字段转成 <img> 可用的 src
// 数据里有两种情况：已带 data:image 前缀的；以及纯 base64（如 /9j/4AAQ...，JPEG）
export function toImageSrc(image: string): string {
	if (!image) return '';
	const v = image.trim();
	if (v.startsWith('data:')) return v;
	if (v.startsWith('http://') || v.startsWith('https://')) return v;
	return 'data:image/jpeg;base64,' + v;
}
