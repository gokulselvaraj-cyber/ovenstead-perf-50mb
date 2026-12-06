export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Partner {
  id: string;
  riskBand: string;
  reasonCode: string;
  customerId?: string;
  approvedBy: string;
  ratePercent: number;
  expiryDate?: string;
  status: string;
  currency: string;
  term?: number;
  channel: string;
  region: string;
  score?: number;
  limitAmount: number;
  feeAmount: number;
  attempts?: number;
  externalId: string;
  dueDate: string;
  createdAt?: string;
  updatedAt: string;
  active: boolean;
  productCode?: string;
  accountId: string;
  amount: number;
  effectiveDate?: string;
  note: string;
  priority: number;
  branchCode?: string;
  reference: string;
}
