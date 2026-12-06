export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Dispute {
  id: string;
  branchCode: string;
  ratePercent: number;
  riskBand?: string;
  attempts: number;
  note: string;
  score?: number;
  priority: number;
  productCode: string;
  customerId?: string;
  updatedAt: string;
  channel: string;
  reasonCode?: string;
  active: boolean;
  reference: string;
  expiryDate?: string;
  amount: number;
  approvedBy: string;
  createdAt?: string;
  dueDate: string;
  status: string;
  term?: number;
  limitAmount: number;
  feeAmount: number;
  region?: string;
  effectiveDate: string;
  accountId: string;
  currency?: string;
  externalId: string;
}
