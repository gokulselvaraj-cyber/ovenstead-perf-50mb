export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface ControlTotal {
  id: string;
  active: boolean;
  effectiveDate: string;
  term?: number;
  limitAmount: number;
  priority: number;
  region?: string;
  riskBand: string;
  updatedAt: string;
  approvedBy?: string;
  ratePercent: number;
  reasonCode: string;
  attempts?: number;
  dueDate: string;
  accountId: string;
  channel?: string;
  amount: number;
  note: string;
  currency?: string;
  customerId: string;
  score: number;
  externalId?: string;
  createdAt: string;
  branchCode: string;
  reference?: string;
  feeAmount: number;
  status: string;
  expiryDate?: string;
  productCode: string;
}
