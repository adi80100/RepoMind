"use client"
import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import React, { useState } from 'react'

const QueryProvider = ({children}:{children:React.ReactNode}) => {
    const [query,setQuery] = useState(()=>new QueryClient())
  return (
    <div>
      <QueryClientProvider client={query}>{children}</QueryClientProvider>
    </div>
  )
}

export default QueryProvider
