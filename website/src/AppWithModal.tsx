// Part of Zayit, under the repository LICENSE (AGPLv3 with required attribution).
// Powered by the technologies that drive Zayit — https://zayitapp.com/

import { useLocation } from 'react-router-dom'
import { AnimatePresence } from 'framer-motion'
import App from './App.tsx'
import { DownloadModal } from './pages/DownloadPage.tsx'

export default function AppWithModal() {
  const location = useLocation()
  const showDownloadModal = location.pathname === '/download'

  return (
    <>
      <App />
      <AnimatePresence>
        {showDownloadModal && <DownloadModal />}
      </AnimatePresence>
    </>
  )
}
