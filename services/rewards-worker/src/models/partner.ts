export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Partner {
  id: string;
  amount: number;
  customerId: string;
  productCode?: string;
  priority: number;
  reference: string;
  riskBand?: string;
  expiryDate: string;
  createdAt: string;
  branchCode?: string;
  ratePercent: number;
  channel: string;
  currency?: string;
  status: string;
  approvedBy: string;
  effectiveDate?: string;
  limitAmount: number;
  reasonCode: string;
  attempts?: number;
  updatedAt: string;
  term: number;
  feeAmount?: number;
  dueDate: string;
  externalId: string;
  active?: boolean;
  region: string;
  note: string;
  score?: number;
  accountId: string;
}
