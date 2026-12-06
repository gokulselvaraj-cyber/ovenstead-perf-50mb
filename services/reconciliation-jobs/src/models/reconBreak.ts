export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface ReconBreak {
  id: string;
  approvedBy: string;
  region: string;
  priority?: number;
  status: string;
  score: number;
  productCode?: string;
  channel: string;
  customerId: string;
  effectiveDate?: string;
  updatedAt: string;
  reference: string;
  attempts?: number;
  externalId: string;
  feeAmount: number;
  currency?: string;
  limitAmount: number;
  createdAt: string;
  term?: number;
  riskBand: string;
  amount: number;
  dueDate?: string;
  expiryDate: string;
  ratePercent: number;
  accountId?: string;
  branchCode: string;
  reasonCode: string;
  active?: boolean;
  note: string;
}
