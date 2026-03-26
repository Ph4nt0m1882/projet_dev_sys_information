<template>
  <div class="absolute bottom-0 left-0 right-0 w-full z-50">
    
    <div class="flex justify-between items-center px-6 pb-2 text-xs opacity-50">
      <div><strong>API</strong> score jeu</div>
      <div>{{ $slidev.nav.currentPage }} / {{ $slidev.nav.total }}</div>
    </div>
    
    <div class="w-full h-1 bg-gray-500/20">
      <div 
        class="h-full bg-gradient-to-r from-blue-400 to-purple-400 transition-all duration-300 ease-out"
        :style="{ width: `${($slidev.nav.currentPage / $slidev.nav.total) * 100}%` }"
      ></div>
    </div>
    
  </div>
</template>
