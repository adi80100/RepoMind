"use client";

import { Suspense, use } from "react";

import {ChatView}  from "@/components/chat/chat-view";
import RequireAuth from "@/components/providers/require-auth";


export default async function ChatPage({
  params,
}: {
  params: Promise<{ repoId: string }>;
}) {
    
//   const { repoId } = use(params);
  const { repoId } = await params;
  return (
    <Suspense fallback={<div>Loading chat...</div>}>
    <RequireAuth>
      <ChatView repoId={repoId} />
    </RequireAuth>
    </Suspense>
  );
}