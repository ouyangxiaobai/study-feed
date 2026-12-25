// Shared by the uni-app home page and the local browser example.
export function resourceFeed() {
  return { page: 0, pages: 0, total: 0, rows: [], busy: false, done: false }
}

export async function nextResources(feed, get, limit = 5) {
  if (feed.busy || feed.done) return
  feed.busy = true
  try {
    const page = feed.page + 1
    const reply = await get('post/list', { page, limit })
    if (!reply || reply.code !== 0 || !reply.page || !Array.isArray(reply.page.list)) {
      throw new Error('资源列表返回格式不正确')
    }
    const data = reply.page
    if (Number(data.currPage) !== page) throw new Error('返回页码不匹配')
    feed.rows = feed.rows.concat(data.list)
    feed.page = page
    feed.pages = Number(data.totalPage)
    feed.total = Number(data.totalCount)
    feed.done = page >= feed.pages || data.list.length === 0
  } finally {
    feed.busy = false
  }
}
